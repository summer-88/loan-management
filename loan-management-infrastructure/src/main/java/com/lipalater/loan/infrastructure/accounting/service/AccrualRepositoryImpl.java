package com.lipalater.loan.infrastructure.accounting.service;

import cn.hutool.core.collection.CollUtil;
import com.lipalater.loan.api.system.ConfigurationDomainService;
import com.lipalater.loan.domain.accounting.repository.AccrualRepository;
import com.lipalater.loan.domain.loan.account.data.LoanChargeData;
import com.lipalater.loan.domain.loan.account.data.LoanInstallmentChargeData;
import com.lipalater.loan.domain.loan.account.data.LoanScheduleAccrualData;
import com.lipalater.loan.dto.loan.enums.LoanStatus;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import com.lipalater.loan.dto.product.loan.enums.AccountingRuleType;
import com.lipalater.loan.dto.product.loan.enums.ChargeTimeType;
import com.lipalater.loan.dto.product.loan.enums.LoanTransactionType;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import com.lipalater.loan.infrastructure.util.JdbcSupport;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class AccrualRepositoryImpl implements AccrualRepository {

  private final JdbcClient jdbcClient;

  private final ConfigurationDomainService configurationDomainService;

  @Override
  public List<LoanScheduleAccrualData> retrievePeriodicAccrualData(LocalDate tillDate) {
    String sql = """
        SELECT loan.id AS loanId, mc.office_id AS officeId,
            loan.accrued_till AS accruedTill,
            loan.repayment_period_frequency AS frequencyEnum,
            loan.interest_calculated_from_date AS interestCalculatedFrom,
            loan.repay_every AS repayEvery,
            ls.installment AS installmentNumber,
            ls.duedate AS duedate,
            ls.fromdate AS fromdate,
            ls.id AS scheduleId,
            loan.product_id AS productId,
            ls.interest_amount AS interest,
            ls.interest_waived_derived AS interestWaived,
            ls.penalty_charges_amount AS penalty,
            ls.fee_charges_amount AS charges,
            ls.accrual_interest_derived AS accinterest,
            ls.accrual_fee_charges_derived AS accfeecharege,
            ls.accrual_penalty_charges_derived AS accpenalty,
            loan.currency_code AS currencyCode,
            loan.currency_digits AS currencyDigits,
            loan.currency_multiples_of AS inMultiplesOf,
            curr.display_symbol AS currencyDisplaySymbol,
            curr.name AS currencyName,
            curr.name_code AS currencyNameCode,
            curr.display_label AS currencyDisplayLabel 
        FROM 
            m_loan_repayment_schedule ls
            LEFT JOIN m_loan loan ON loan.id = ls.loan_id
            LEFT JOIN m_product_loan mpl ON mpl.id = loan.product_id
            LEFT JOIN customer mc ON mc.id = loan.client_id
            LEFT JOIN org_currency curr ON curr.CODE = loan.currency_code
            LEFT JOIN m_loan_recalculation_details AS recaldet ON loan.id = recaldet.loan_id
        WHERE  
            (recaldet.is_compounding_to_be_posted_as_transaction IS NULL OR recaldet.is_compounding_to_be_posted_as_transaction = false) 
            AND (
                ((ls.fee_charges_amount <> COALESCE(ls.accrual_fee_charges_derived, 0)) 
                OR (ls.penalty_charges_amount <> COALESCE(ls.accrual_penalty_charges_derived, 0)) 
                OR (ls.interest_amount <> COALESCE(ls.accrual_interest_derived, 0)))
                AND loan.loan_status=:active 
                AND mpl.accounting_rule=:rule 
                AND (loan.closedon_date <= :tillDate OR loan.closedon_date IS NULL) 
                AND loan.is_npa=false 
                AND (
                    ls.duedate <= :tillDate 
                    OR (ls.duedate > :tillDate AND ls.fromdate < :tillDate)
                )
            ) 
        """;

    Map<String, Object> params = new HashMap<>();

    LocalDate organisationStartDate = configurationDomainService.retrieveOrganisationStartDate();
    if (organisationStartDate != null) {
      sql += " and ls.duedate > :organisationStartDate ";
      params.put("organisationStartDate", organisationStartDate);
    }
    sql += " order by loan.id,ls.duedate ";

    params.put("active", LoanStatus.ACTIVE.name());
    params.put("rule", AccountingRuleType.ACCRUAL_PERIODIC.name());
    params.put("tillDate", tillDate);

    return jdbcClient.sql(sql).params(params).query(new LoanScheduleAccrualDataRowMapper()).list();
  }

  @Override
  public List<LoanChargeData> retrieveLoanChargesForAccrual(Long loanId) {
    String sql = """
            SELECT 
                lc.id AS id,
                lc.charge_id AS chargeId,
                lc.amount AS amountDue,
                lc.amount_waived_derived AS amountWaived,
                lc.charge_time_type AS chargeTime,
                SUM(cp.amount) AS amountAccrued,
                lc.is_penalty AS penalty,
                lc.due_for_collection_as_of_date AS dueAsOfDate
            FROM 
                m_loan_charge lc
            LEFT JOIN (
                SELECT 
                    lcp.loan_charge_id,
                    lcp.amount
                FROM 
                    m_loan_charge_paid_by lcp
                    INNER JOIN m_loan_transaction lt ON lt.id = lcp.loan_transaction_id 
                        AND lt.is_reversed = FALSE 
                        AND lt.transaction_type = :transactionType 
                        AND lt.loan_id = :loanId 
            ) cp ON cp.loan_charge_id = lc.id
            WHERE 
                lc.loan_id = :loanId 
                AND lc.is_active = TRUE
            GROUP BY 
                lc.id
            ORDER BY 
                lc.charge_time_type ASC,
                lc.due_for_collection_as_of_date ASC,
                lc.is_penalty ASC
        """;

    Map<String, Object> params = new HashMap<>();
    params.put("transactionType", LoanTransactionType.ACCRUAL.name());
    params.put("loanId", loanId);

    return jdbcClient.sql(sql).params(params).query(new LoanChargeDataRowMapper()).list();
  }

  @Override
  public List<LoanChargeData> updateLoanChargesWithUnrecognizedIncome(Long loanId,
      List<LoanChargeData> loanChargeDatas) {
    String sql = """
            SELECT 
                lc.id AS id,
                SUM(wt.unrecognized_income_portion) AS amountUnrecognized
            FROM 
                m_loan_charge lc
            LEFT JOIN (
                SELECT 
                    cpb.loan_charge_id,
                    lt.unrecognized_income_portion
                FROM 
                    m_loan_charge_paid_by cpb
                    INNER JOIN m_loan_transaction lt ON lt.id = cpb.loan_transaction_id 
                        AND lt.is_reversed = FALSE 
                        AND lt.transaction_type = :transactionType 
                        AND lt.loan_id = :loanId 
            ) wt ON wt.loan_charge_id = lc.id
            WHERE 
                lc.loan_id = :loanId 
                AND lc.is_active = TRUE
            GROUP BY 
                lc.id
            ORDER BY 
                lc.charge_time_type ASC,
                lc.due_for_collection_as_of_date ASC,
                lc.is_penalty ASC
        """;

    Map<String, Object> params = new HashMap<>();
    params.put("transactionType", LoanTransactionType.WAIVE_CHARGES.name());
    params.put("loanId", loanId);

    return jdbcClient.sql(sql).params(params)
        .query(new LoanChargeUnRecognizedIncomeMapper(loanChargeDatas)).list();
  }

  @Override
  public List<LoanInstallmentChargeData> retrieveInstallmentLoanChargesForAccrual(
      Long loanChargeId) {
    String sql = """
            SELECT 
                lsi.installment AS installmentNumber,
                lsi.duedate AS dueAsOfDate,
                lic.amount_outstanding_derived AS amountOutstanding,
                lic.amount AS amount,
                lic.is_paid_derived AS paid,
                lic.amount_waived_derived AS amountWaived,
                SUM(cp.amount) AS amountAccrued,
                lic.waived AS waied
            FROM 
                m_loan_installment_charge lic
                JOIN m_loan_repayment_schedule lsi ON lsi.id = lic.loan_schedule_id
                LEFT JOIN (
                    SELECT 
                        lcp.loan_charge_id,
                        lcp.amount AS amount,
                        lcp.installment_number
                    FROM 
                        m_loan_charge_paid_by lcp
                        INNER JOIN m_loan_transaction lt ON lt.id = lcp.loan_transaction_id 
                            AND lt.is_reversed = FALSE 
                            AND lt.transaction_type = :transactionType
                ) cp ON cp.loan_charge_id = lic.loan_charge_id 
                    AND cp.installment_number = lsi.installment
            WHERE 
                lic.loan_charge_id = :loanChargeId
            GROUP BY 
                lsi.installment,
                lsi.duedate,
                lic.amount_outstanding_derived,
                lic.amount,
                lic.is_paid_derived,
                lic.amount_waived_derived,
                lic.waived
        """;

    Map<String, Object> params = new HashMap<>();
    params.put("transactionType", LoanTransactionType.ACCRUAL.name());
    params.put("loanChargeId", loanChargeId);

    return jdbcClient.sql(sql).params(params).query(new LoanInstallmentChargeAccrualMapper())
        .list();
  }

  @Override
  public List<LoanInstallmentChargeData> updateInstallmentLoanChargesWithUnrecognizedIncome(
      Long loanChargeId, Map<Integer, LoanInstallmentChargeData> installmentChargeDatas) {
    String sql = """
            SELECT 
                cpb.installment_number AS installmentNumber,
                SUM(lt.unrecognized_income_portion) AS amountUnrecognized
            FROM 
                m_loan_charge_paid_by cpb
                INNER JOIN m_loan_transaction lt ON lt.id = cpb.loan_transaction_id 
                    AND lt.is_reversed = FALSE 
                    AND lt.transaction_type = :transactionType
            WHERE 
                cpb.loan_charge_id = :loanChargeId 
            GROUP BY 
                cpb.installment_number
        """;

    Map<String, Object> params = new HashMap<>();
    params.put("transactionType", LoanTransactionType.WAIVE_CHARGES);
    params.put("loanChargeId", loanChargeId);

    return jdbcClient.sql(sql).params(params)
        .query(new LoanInstallmentChargeUnRecognizedIncomeMapper(installmentChargeDatas)).list();
  }

  private static class LoanScheduleAccrualDataRowMapper implements
      RowMapper<LoanScheduleAccrualData> {

    @Override
    public LoanScheduleAccrualData mapRow(ResultSet rs, int rowNum) throws SQLException {
      final Long loanId = rs.getLong("loanId");
      final Long officeId = rs.getLong("officeId");
      final LocalDate accruedTill = JdbcSupport.getLocalDate(rs, "accruedTill");
      final LocalDate interestCalculatedFrom = JdbcSupport.getLocalDate(rs,
          "interestCalculatedFrom");
      final Integer installmentNumber = JdbcSupport.getInteger(rs, "installmentNumber");

      final String frequencyEnum = rs.getString("frequencyEnum");
      final Integer repayEvery = JdbcSupport.getInteger(rs, "repayEvery");
      final PeriodFrequencyType frequency = PeriodFrequencyType.valueOf(frequencyEnum);
      final LocalDate dueDate = JdbcSupport.getLocalDate(rs, "duedate");
      final LocalDate fromDate = JdbcSupport.getLocalDate(rs, "fromdate");
      final Long repaymentScheduleId = rs.getLong("scheduleId");
      final Long loanProductId = rs.getLong("productId");
      final BigDecimal interestIncome = JdbcSupport.getBigDecimalDefaultToNullIfZero(rs,
          "interest");
      final BigDecimal feeIncome = JdbcSupport.getBigDecimalDefaultToNullIfZero(rs, "charges");
      final BigDecimal penaltyIncome = JdbcSupport.getBigDecimalDefaultToNullIfZero(rs, "penalty");
      final BigDecimal interestIncomeWaived = JdbcSupport.getBigDecimalDefaultToNullIfZero(rs,
          "interestWaived");
      final BigDecimal accruedInterestIncome = JdbcSupport.getBigDecimalDefaultToNullIfZero(rs,
          "accinterest");
      final BigDecimal accruedFeeIncome = JdbcSupport.getBigDecimalDefaultToNullIfZero(rs,
          "accfeecharege");
      final BigDecimal accruedPenaltyIncome = JdbcSupport.getBigDecimalDefaultToNullIfZero(rs,
          "accpenalty");

      final String currencyCode = rs.getString("currencyCode");
      final String currencyName = rs.getString("currencyName");
      final String currencyNameCode = rs.getString("currencyNameCode");
      final String currencyDisplaySymbol = rs.getString("currencyDisplaySymbol");
      final Integer currencyDigits = JdbcSupport.getInteger(rs, "currencyDigits");
      final Integer inMultiplesOf = JdbcSupport.getInteger(rs, "inMultiplesOf");
      final String currencyDisplayLabel = rs.getString("currencyDisplayLabel");
      final CurrencyDto currencyData = new CurrencyDto(currencyCode, currencyName, currencyDigits,
          inMultiplesOf,
          currencyDisplaySymbol, currencyNameCode, currencyDisplayLabel);

      return new LoanScheduleAccrualData(loanId, officeId, installmentNumber, accruedTill,
          frequency, repayEvery, dueDate, fromDate,
          repaymentScheduleId, loanProductId, interestIncome, feeIncome, penaltyIncome,
          accruedInterestIncome, accruedFeeIncome,
          accruedPenaltyIncome, currencyData, interestCalculatedFrom, interestIncomeWaived);
    }
  }

  private static class LoanChargeDataRowMapper implements RowMapper<LoanChargeData> {

    @Override
    public LoanChargeData mapRow(ResultSet rs, int rowNum) throws SQLException {
      final Long id = rs.getLong("id");
      final Long chargeId = rs.getLong("chargeId");
      final BigDecimal amount = rs.getBigDecimal("amountDue");
      final BigDecimal amountAccrued = rs.getBigDecimal("amountAccrued");
      final BigDecimal amountWaived = rs.getBigDecimal("amountWaived");

      final ChargeTimeType chargeTimeType = ChargeTimeType.valueOf(rs.getString("chargeTime"));

      final LocalDate dueAsOfDate = JdbcSupport.getLocalDate(rs, "dueAsOfDate");
      final boolean penalty = rs.getBoolean("penalty");

      return new LoanChargeData(id, chargeId, dueAsOfDate, chargeTimeType, amount, amountAccrued,
          amountWaived, penalty);
    }
  }

  private static class LoanChargeUnRecognizedIncomeMapper implements RowMapper<LoanChargeData> {

    private final Map<Long, LoanChargeData> chargeDataMap;

    LoanChargeUnRecognizedIncomeMapper(final List<LoanChargeData> datas) {
      this.chargeDataMap = CollUtil.isEmpty(datas) ? new HashMap<>()
          : datas.stream().collect(Collectors.toMap(LoanChargeData::getId,
              Function.identity(), (k1, k2) -> k1));
    }

    @Override
    public LoanChargeData mapRow(ResultSet rs, int rowNum) throws SQLException {
      final Long id = rs.getLong("id");
      final BigDecimal amountUnrecognized = rs.getBigDecimal("amountUnrecognized");

      LoanChargeData chargeData = this.chargeDataMap.get(id);
      return new LoanChargeData(amountUnrecognized, chargeData);
    }
  }

  private static class LoanInstallmentChargeAccrualMapper implements
      RowMapper<LoanInstallmentChargeData> {

    @Override
    public LoanInstallmentChargeData mapRow(ResultSet rs, int rowNum) throws SQLException {
      final Integer installmentNumber = rs.getInt("installmentNumber");
      final LocalDate dueAsOfDate = JdbcSupport.getLocalDate(rs, "dueAsOfDate");
      final BigDecimal amountOutstanding = rs.getBigDecimal("amountOutstanding");
      final BigDecimal amount = rs.getBigDecimal("amount");
      final BigDecimal amountWaived = rs.getBigDecimal("amountWaived");
      final boolean paid = rs.getBoolean("paid");
      final boolean waived = rs.getBoolean("waied");
      final BigDecimal amountAccrued = rs.getBigDecimal("amountAccrued");

      return new LoanInstallmentChargeData(installmentNumber, dueAsOfDate, amount,
          amountOutstanding, amountWaived, paid, waived,
          amountAccrued);
    }
  }

  private record LoanInstallmentChargeUnRecognizedIncomeMapper(
      Map<Integer, LoanInstallmentChargeData> installmentChargeDatas) implements
      RowMapper<LoanInstallmentChargeData> {

    @Override
    public LoanInstallmentChargeData mapRow(ResultSet rs, int rowNum) throws SQLException {
      final Integer installmentNumber = rs.getInt("installmentNumber");
      final BigDecimal amountUnrecognized = rs.getBigDecimal("amountUnrecognized");
      LoanInstallmentChargeData installmentChargeData = this.installmentChargeDatas.get(
          installmentNumber);
      return new LoanInstallmentChargeData(installmentChargeData, amountUnrecognized);
    }
  }
}
