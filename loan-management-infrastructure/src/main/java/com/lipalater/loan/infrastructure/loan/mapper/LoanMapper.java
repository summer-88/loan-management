package com.lipalater.loan.infrastructure.loan.mapper;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.account.model.LoanSummary;
import com.lipalater.loan.domain.loan.account.model.LoanTransaction;
import com.lipalater.loan.domain.loan.model.LoanArrearsAging;
import com.lipalater.loan.domain.loan.product.model.LoanProductRelatedDetail;
import com.lipalater.loan.dto.loan.account.LoanChargeDto;
import com.lipalater.loan.dto.loan.account.LoanDetailDto;
import com.lipalater.loan.dto.loan.account.LoanDetailInfoDto;
import com.lipalater.loan.dto.loan.account.LoanDto;
import com.lipalater.loan.dto.loan.account.LoanSummaryInfoDto;
import com.lipalater.loan.infrastructure.common.mapper.CycleAvoidingMappingContext;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanEntity;
import com.lipalater.loan.infrastructure.loan.entity.LoanSummaryEntity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import org.mapstruct.Context;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

@Mapper(config = MapstructMapperConfig.class, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LoanMapper {

  @Named("toDto")
  @Mapping(target = "branchName", source = "loanOfficer.office.name")
  @Mapping(target = "officerName", expression = "java(loan.getLoanOfficer().getFirstName() + \" \" + loan.getLoanOfficer().getLastName())")
  @Mapping(target = "customerName", expression = "java(loan.getClient().getFirstName() + (loan.getClient().getMiddleName() != null && !loan.getClient().getMiddleName().equals(\"\") ? \" \" + loan.getClient().getMiddleName() : \"\") + \" \" + loan.getClient().getLastName())")
  @Mapping(target = "loanProductName", source = "loanProduct.name")
  @Mapping(target = "totalPrincipalDisbursed", source = "summary.totalPrincipalDisbursed")
  @Mapping(target = "totalOutstanding", source = "summary.totalOutstanding")
  LoanDto toDto(Loan loan);

  @IterableMapping(qualifiedByName = "toDto")
  List<LoanDto> toDtoList(List<Loan> domains);

  @Mapping(target = "customerId", source = "client.id")
  @Mapping(target = "customerName", expression = "java(loan.getClient().getFirstName() + (loan.getClient().getMiddleName() != null && !loan.getClient().getMiddleName().equals(\"\") ? \" \" + loan.getClient().getMiddleName() : \"\") + \" \" + loan.getClient().getLastName())")
  @Mapping(target = "loanOfficer", expression = "java(loan.getLoanOfficer().getFirstName() + \" \" + loan.getLoanOfficer().getLastName())")
  @Mapping(target = "originalOfficer", source = "client.officeName")
  LoanDetailDto toDetailDto(Loan loan);

  @Named("toDomain")
  Loan toDomain(LoanEntity entity);

  @IterableMapping(qualifiedByName = "toDomain")
  List<Loan> toDomainList(List<LoanEntity> entities);

  LoanSummary summaryMap(LoanSummaryEntity value);

  default LoanDetailDto getDetail(Loan loan) {
    LoanDetailDto loanDetailDto = toDetailDto(loan);

    setSummary(loan, loanDetailDto);
    setDetail(loan, loanDetailDto);

    return loanDetailDto;
  }

  default void setSummary(Loan loan, LoanDetailDto loanDetailDto) {
    LoanSummaryInfoDto loanSummaryInfoDto = new LoanSummaryInfoDto();
    loanSummaryInfoDto.setLoanCycle(loan.getLoanCounter());
    loanSummaryInfoDto.setLoanProductCycle(loan.getLoanProductCounter());

    LoanArrearsAging loanArrearsAging = loan.getLoanArrearsAging();
    if (loanArrearsAging != null) {
      loanSummaryInfoDto.setAmountInArrears(loan.getLoanArrearsAging().getTotalOverdueDerived());
      loanSummaryInfoDto.setDaysInArrears(
          DateUtil.between(
              Date.from(loan.getLoanArrearsAging().getOverdueSinceDateDerived().atStartOfDay(
                  ZoneId.systemDefault()).toInstant()), new Date(),
              DateUnit.DAY, true));

      loanSummaryInfoDto.setTotalPrincipalOverdue(loanArrearsAging.getPrincipalOverdueDerived());
      loanSummaryInfoDto.setTotalInterestOverdue(loanArrearsAging.getInterestOverdueDerived());
      loanSummaryInfoDto.setTotalFeeChargesOverdue(loanArrearsAging.getFeeChargesOverdueDerived());
      loanSummaryInfoDto.setTotalPenaltyChargesOverdue(
          loanArrearsAging.getPenaltyChargesOverdueDerived());
    }

    loanSummaryInfoDto.setDateDisbursed(loan.getDisbursementDate());

    List<LoanTransaction> loanTransactionList = loan.getLoanTransactions();
    if (CollUtil.isNotEmpty(loanTransactionList)) {
      Optional<LoanTransaction> loanTransactionOptional = loanTransactionList.stream()
          .filter(t -> t.isRepayment() && !t.isReversed())
          .max(Comparator.comparing(LoanTransaction::getTransactionDate));

      loanSummaryInfoDto.setLastPaymentDate(loanTransactionOptional
          .map(LoanTransaction::getTransactionDate).orElse(null));
      loanSummaryInfoDto.setLastPaymentAmount(loanTransactionOptional
          .map(LoanTransaction::getAmount).orElse(null));
    }

    List<LoanRepaymentScheduleInstallment> loanRepaymentScheduleInstallmentList = loan.getRepaymentScheduleInstallments();
    if (CollUtil.isNotEmpty(loanRepaymentScheduleInstallmentList)) {
      Optional<LoanRepaymentScheduleInstallment> loanRepaymentScheduleInstallmentMinOptional = loanRepaymentScheduleInstallmentList.stream()
          .filter(r -> !r.getObligationsMet() && !r.getDueDate().isBefore(
              LocalDate.now()))
          .min(Comparator.comparing(LoanRepaymentScheduleInstallment::getDueDate));

      loanSummaryInfoDto.setNextPaymentDate(loanRepaymentScheduleInstallmentMinOptional
          .map(LoanRepaymentScheduleInstallment::getDueDate).orElse(null));
      loanSummaryInfoDto.setNextPaymentAmount(loanRepaymentScheduleInstallmentMinOptional
          .map(installment -> installment.getTotalOutstanding(loan.getCurrency()).getAmount())
          .orElse(null));

      Optional<LoanRepaymentScheduleInstallment> loanRepaymentScheduleInstallmentMaxOptional = loanRepaymentScheduleInstallmentList.stream()
          .max(Comparator.comparing(LoanRepaymentScheduleInstallment::getDueDate));
      loanSummaryInfoDto.setFinalPaymentExpected(loanRepaymentScheduleInstallmentMaxOptional
          .map(LoanRepaymentScheduleInstallment::getDueDate).orElse(null));

      AtomicInteger overdueTermCnt = new AtomicInteger(0);
      loanRepaymentScheduleInstallmentList.forEach(l -> {
        if (l.getObligationsMetOnDate() == null) {
          if (LocalDate.now().isAfter(l.getDueDate())) {
            overdueTermCnt.incrementAndGet();
          }
        } else {
          if (l.getObligationsMetOnDate().isAfter(l.getDueDate())) {
            overdueTermCnt.incrementAndGet();
          }
        }
      });
      int successNum = loanRepaymentScheduleInstallmentList.size() - overdueTermCnt.get();
      loanSummaryInfoDto.setTimelyRepayments(new BigDecimal(String.valueOf(successNum)).multiply(new BigDecimal("100"))
          .divide(new BigDecimal(String.valueOf(loanRepaymentScheduleInstallmentList.size())), 6, RoundingMode.HALF_UP));
    }

    LoanSummary loanSummary = loan.getSummary();
    if (loanSummary != null) {
      loanSummaryInfoDto.setTotalPrincipalDisbursed(loanSummary.getTotalPrincipalDisbursed());
      loanSummaryInfoDto.setTotalPrincipalRepaid(loanSummary.getTotalPrincipalRepaid());
      loanSummaryInfoDto.setTotalPrincipalOutstanding(loanSummary.getTotalPrincipalOutstanding());
      loanSummaryInfoDto.setTotalInterestCharged(loanSummary.getTotalInterestCharged());
      loanSummaryInfoDto.setTotalInterestRepaid(loanSummary.getTotalInterestRepaid());
      loanSummaryInfoDto.setTotalInterestOutstanding(loanSummary.getTotalInterestOutstanding());
      loanSummaryInfoDto.setTotalFeeChargesCharged(loanSummary.getTotalFeeChargesCharged());
      loanSummaryInfoDto.setTotalFeeChargesRepaid(loanSummary.getTotalFeeChargesRepaid());
      loanSummaryInfoDto.setTotalFeeChargesOutstanding(loanSummary.getTotalFeeChargesOutstanding());
      loanSummaryInfoDto.setTotalPenaltyChargesCharged(loanSummary.getTotalPenaltyChargesCharged());
      loanSummaryInfoDto.setTotalPenaltyChargesRepaid(loanSummary.getTotalPenaltyChargesRepaid());
      loanSummaryInfoDto.setTotalPenaltyChargesOutstanding(
          loanSummary.getTotalPenaltyChargesOutstanding());
    }

    loanDetailDto.setSummary(loanSummaryInfoDto);
  }

  default void setDetail(Loan loan, LoanDetailDto loanDetailDto) {
    LoanDetailInfoDto loanDetailInfoDto = new LoanDetailInfoDto();

    LoanProductRelatedDetail loanRepaymentScheduleDetail = loan.getLoanProductRelatedDetail();

    loanDetailInfoDto.setAccountNumber(loan.getAccountNumber());
    loanDetailInfoDto.setApprovedPrincipal(loan.getApprovedPrincipal());

    if (loanRepaymentScheduleDetail != null) {
      loanDetailInfoDto.setInterestRatePerPeriod(loanRepaymentScheduleDetail.getNominalInterestRatePerPeriod());
      loanDetailInfoDto.setInterestRatePeriodFrequencyType(loanRepaymentScheduleDetail.getInterestPeriodFrequencyType());
      loanDetailInfoDto.setRepaymentEvery(loanRepaymentScheduleDetail.getRepayEvery());
      loanDetailInfoDto.setRepaymentPeriodFrequencyType(loanRepaymentScheduleDetail.getRepaymentPeriodFrequencyType());
      loanDetailInfoDto.setInterestType(loanRepaymentScheduleDetail.getInterestType());
    }

    loanDetailInfoDto.setTermFrequency(loan.getTermFrequency());
    loanDetailInfoDto.setTermPeriodFrequencyType(loan.getTermPeriodFrequencyType());
    loanDetailInfoDto.setLoanProductName(loan.getLoanProduct().getName());
    loanDetailInfoDto.setLoanPurpose(loan.getLoanPurpose().getName());

    if (CollUtil.isNotEmpty(loan.getCharges())) {
      loan.getCharges().forEach(c -> {
        if (c.getActive()) {
          LoanChargeDto loanChargeDto = new LoanChargeDto();
          loanChargeDto.setName(c.getCharge().getName());
          loanChargeDto.setType(c.getChargeCalculation());
          loanChargeDto.setAmount(c.getAmount());
          loanChargeDto.setChargeTimeType(c.getChargeTime());
          loanChargeDto.setDueDate(c.getDueDate());
          loanChargeDto.setChargeType(c.getChargePaymentMode());
          loanChargeDto.setPaid(c.isPaid());
          loanChargeDto.setWaived(c.isWaived());
          loanDetailInfoDto.getChargeList().add(loanChargeDto);
        }
      });
    }

    loanDetailDto.setDetail(loanDetailInfoDto);
  }

  void updateDomain(LoanEntity loanEntity,@MappingTarget Loan loan,@Context CycleAvoidingMappingContext context);

  LoanEntity toEntity(Loan loan,@Context CycleAvoidingMappingContext context);
}
