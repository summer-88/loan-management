package com.lipalater.loan.infrastructure.loan.mapper;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanCharge;
import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.account.model.LoanSummary;
import com.lipalater.loan.domain.loan.model.LoanArrearsAging;
import com.lipalater.loan.domain.loan.product.model.LoanProductRelatedDetail;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.dto.loan.account.LoanChargeDto;
import com.lipalater.loan.dto.loan.account.LoanDetailDto;
import com.lipalater.loan.dto.loan.account.LoanDetailInfoDto;
import com.lipalater.loan.dto.loan.account.LoanInfoDto;
import com.lipalater.loan.dto.loan.account.LoanRepaymentScheduleDto;
import com.lipalater.loan.dto.loan.account.LoanSimpleDto;
import com.lipalater.loan.dto.loan.account.LoanSimpleTransactionDto;
import com.lipalater.loan.dto.loan.account.LoanSummaryInfoDto;
import com.lipalater.loan.dto.loan.account.PeriodDto;
import com.lipalater.loan.dto.loan.enums.TransactionType;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.util.DateUtils;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

@Mapper(config = MapstructMapperConfig.class, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LoanMapper {

  @Named("toDto")
  @Mapping(target = "branchName", source = "loanOfficer.office.name")
  @Mapping(target = "officerName", expression = "java(loan.getLoanOfficer() != null ? loan.getLoanOfficer().getFirstName() + \" \" + loan.getLoanOfficer().getLastName() : null)")
  @Mapping(target = "customerName", expression = "java(loan.getClient().getFirstName() + (loan.getClient().getMiddleName() != null && !loan.getClient().getMiddleName().equals(\"\") ? \" \" + loan.getClient().getMiddleName() : \"\") + \" \" + loan.getClient().getLastName())")
  @Mapping(target = "loanProductName", source = "loanProduct.name")
  @Mapping(target = "totalPrincipalDisbursed", source = "summary.totalPrincipalDisbursed")
  @Mapping(target = "totalOutstanding", source = "summary.totalOutstanding")
  LoanSimpleDto toDto(Loan loan);

  @IterableMapping(qualifiedByName = "toDto")
  List<LoanSimpleDto> toDtoList(List<Loan> domains);

  @Mapping(target = "productId", source = "loanProduct.id")
  @Mapping(target = "name", source = "loanProduct.name")
  @Mapping(target = "customerId", source = "client.id")
  @Mapping(target = "customerName", expression = "java(loan.getClient().getFirstName() + (loan.getClient().getMiddleName() != null && !loan.getClient().getMiddleName().equals(\"\") ? \" \" + loan.getClient().getMiddleName() : \"\") + \" \" + loan.getClient().getLastName())")
  @Mapping(target = "loanOfficer", expression = "java(loan.getLoanOfficer() != null ? loan.getLoanOfficer().getFirstName() + \" \" + loan.getLoanOfficer().getLastName() : null)")
  @Mapping(target = "originalOfficer", source = "client.office.name")
  LoanInfoDto toInfoDto(Loan loan);

  default LoanDetailDto getLoanDetail(Loan loan) {
    LoanDetailDto loanDetailDto = new LoanDetailDto();

    loanDetailDto.setInfo(toInfoDto(loan));
    loanDetailDto.setSummary(getSummary(loan));
    loanDetailDto.setDetail(getDetail(loan));
    loanDetailDto.setRepaymentSchedule(getRepaymentSchedule(loan));
    loanDetailDto.setTransactions(getTransactions(loan));

    return loanDetailDto;
  }

  default LoanSummaryInfoDto getSummary(Loan loan) {
    LoanSummaryInfoDto loanSummaryInfoDto = new LoanSummaryInfoDto();
    loanSummaryInfoDto.setLoanCycle(loan.getLoanCounter());
    loanSummaryInfoDto.setLoanProductCycle(loan.getLoanProductCounter());
    loanSummaryInfoDto.setIsNpa(loan.getIsNpa());

    LoanArrearsAging loanArrearsAging = loan.getLoanArrearsAging();
    loanSummaryInfoDto.setAmountInArrears(Optional.ofNullable(loanArrearsAging)
        .map(LoanArrearsAging::getTotalOverdueDerived).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setDaysInArrears(
        Optional.ofNullable(loanArrearsAging)
            .map(LoanArrearsAging::getOverdueSinceDateDerived)
            .map(d -> DateUtil.betweenDay(DateUtils.transferLocalDateToDate(d), new Date(), true))
            .orElse(0L));
    loanSummaryInfoDto.setTotalPrincipalOverdue(Optional.ofNullable(loanArrearsAging)
        .map(LoanArrearsAging::getPrincipalOverdueDerived).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalInterestOverdue(Optional.ofNullable(loanArrearsAging)
        .map(LoanArrearsAging::getInterestOverdueDerived).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalFeeChargesOverdue(Optional.ofNullable(loanArrearsAging)
        .map(LoanArrearsAging::getFeeChargesOverdueDerived).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalPenaltyChargesOverdue(Optional.ofNullable(loanArrearsAging)
        .map(LoanArrearsAging::getPenaltyChargesOverdueDerived).orElse(BigDecimal.ZERO));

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
      loanSummaryInfoDto.setTimelyRepayments(
          new BigDecimal(String.valueOf(successNum)).multiply(new BigDecimal("100"))
              .divide(new BigDecimal(String.valueOf(loanRepaymentScheduleInstallmentList.size())),
                  6, RoundingMode.HALF_UP));
    }

    LoanSummary loanSummary = loan.getSummary();
    loanSummaryInfoDto.setTotalPrincipalDisbursed(Optional.ofNullable(loanSummary)
        .map(LoanSummary::getTotalPrincipalDisbursed).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalPrincipalRepaid(Optional.ofNullable(loanSummary)
        .map(LoanSummary::getTotalPrincipalRepaid).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalPrincipalOutstanding(Optional.ofNullable(loanSummary)
        .map(LoanSummary::getTotalPrincipalOutstanding).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalInterestCharged(Optional.ofNullable(loanSummary)
        .map(LoanSummary::getTotalInterestCharged).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalInterestRepaid(Optional.ofNullable(loanSummary)
        .map(LoanSummary::getTotalInterestRepaid).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalInterestOutstanding(Optional.ofNullable(loanSummary)
        .map(LoanSummary::getTotalInterestOutstanding).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalFeeChargesCharged(Optional.ofNullable(loanSummary)
        .map(LoanSummary::getTotalFeeChargesCharged).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalFeeChargesRepaid(Optional.ofNullable(loanSummary)
        .map(LoanSummary::getTotalFeeChargesRepaid).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalFeeChargesOutstanding(Optional.ofNullable(loanSummary)
        .map(LoanSummary::getTotalFeeChargesOutstanding).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalPenaltyChargesCharged(Optional.ofNullable(loanSummary)
        .map(LoanSummary::getTotalPenaltyChargesCharged).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalPenaltyChargesRepaid(Optional.ofNullable(loanSummary)
        .map(LoanSummary::getTotalPenaltyChargesRepaid).orElse(BigDecimal.ZERO));
    loanSummaryInfoDto.setTotalPenaltyChargesOutstanding(Optional.ofNullable(loanSummary)
        .map(LoanSummary::getTotalPenaltyChargesOutstanding).orElse(BigDecimal.ZERO));

    loanSummaryInfoDto.setTotalContract(loanSummaryInfoDto.getTotalPrincipalDisbursed().add(loanSummaryInfoDto.getTotalInterestCharged())
        .add(loanSummaryInfoDto.getTotalFeeChargesCharged()).add(loanSummaryInfoDto.getTotalPenaltyChargesCharged()));
    loanSummaryInfoDto.setTotalPaid(loanSummaryInfoDto.getTotalPrincipalRepaid().add(loanSummaryInfoDto.getTotalInterestRepaid())
        .add(loanSummaryInfoDto.getTotalFeeChargesRepaid()).add(loanSummaryInfoDto.getTotalPenaltyChargesRepaid()));
    loanSummaryInfoDto.setTotalOutstanding(loanSummaryInfoDto.getTotalPrincipalOutstanding().add(loanSummaryInfoDto.getTotalInterestOutstanding())
        .add(loanSummaryInfoDto.getTotalFeeChargesOutstanding()).add(loanSummaryInfoDto.getTotalPenaltyChargesOutstanding()));
    loanSummaryInfoDto.setTotalOverdue(loanSummaryInfoDto.getTotalPrincipalOverdue().add(loanSummaryInfoDto.getTotalInterestOverdue())
        .add(loanSummaryInfoDto.getTotalFeeChargesOverdue()).add(loanSummaryInfoDto.getTotalPenaltyChargesOverdue()));

    return loanSummaryInfoDto;
  }

  default LoanDetailInfoDto getDetail(Loan loan) {
    LoanDetailInfoDto loanDetailInfoDto = new LoanDetailInfoDto();

    LoanProductRelatedDetail loanRepaymentScheduleDetail = loan.getLoanProductRelatedDetail();

    loanDetailInfoDto.setAccountNumber(loan.getAccountNumber());
    loanDetailInfoDto.setApprovedPrincipal(loan.getApprovedPrincipal());

    if (loanRepaymentScheduleDetail != null) {
      loanDetailInfoDto.setInterestRatePerPeriod(
          loanRepaymentScheduleDetail.getNominalInterestRatePerPeriod());
      loanDetailInfoDto.setInterestRatePeriodFrequencyType(
          loanRepaymentScheduleDetail.getInterestPeriodFrequencyType());
      loanDetailInfoDto.setRepaymentEvery(loanRepaymentScheduleDetail.getRepayEvery());
      loanDetailInfoDto.setRepaymentPeriodFrequencyType(
          loanRepaymentScheduleDetail.getRepaymentPeriodFrequencyType());
      loanDetailInfoDto.setInterestType(loanRepaymentScheduleDetail.getInterestType());
    }

    loanDetailInfoDto.setTermFrequency(loan.getTermFrequency());
    loanDetailInfoDto.setTermPeriodFrequencyType(loan.getTermPeriodFrequencyType());
    loanDetailInfoDto.setLoanProductName(loan.getLoanProduct().getName());
    loanDetailInfoDto.setLoanPurpose(
        loan.getLoanPurpose() == null ? null : loan.getLoanPurpose().getLabel());

    if (CollUtil.isNotEmpty(loan.getCharges())) {
      loan.getCharges().forEach(c -> {
        if (c.isActive()) {
          LoanChargeDto loanChargeDto = new LoanChargeDto();
          loanChargeDto.setName(c.getCharge().getName());
          loanChargeDto.setType(c.getChargeCalculation());
          loanChargeDto.setAmount(c.getAmount());
          loanChargeDto.setChargeTimeType(c.getChargeTime());
          loanChargeDto.setDueDate(c.getDueDate());
          loanChargeDto.setChargeType(c.getChargePaymentMode());
          loanChargeDto.setPaid(c.isPaid());
          loanChargeDto.setWaived(c.isWaived());
          loanChargeDto.setIsPenalty(c.isPenaltyCharge());
          loanDetailInfoDto.getChargeList().add(loanChargeDto);
        }
      });
    }

    if (loan.getFund() != null) {
      loanDetailInfoDto.setOriginOfFunding(loan.getFund().getName());
    }

    return loanDetailInfoDto;
  }

  default LoanRepaymentScheduleDto getRepaymentSchedule(Loan loan) {
    LoanRepaymentScheduleDto loanRepaymentScheduleDto = new LoanRepaymentScheduleDto();

    if (CollUtil.isNotEmpty(loan.getRepaymentScheduleInstallments())) {
      if (loan.getSummary() != null) {
        LoanSummary summary = loan.getSummary();
        loanRepaymentScheduleDto.setTotalPrincipalDisbursed(summary.getTotalPrincipalDisbursed());
        loanRepaymentScheduleDto.setTotalPrincipalDue(
            loanRepaymentScheduleDto.getTotalPrincipalDisbursed());
        loanRepaymentScheduleDto.setTotalInterestCharged(summary.getTotalInterestCharged());
        loanRepaymentScheduleDto.setTotalFeeChargesCharged(summary.getTotalFeeChargesCharged());
        loanRepaymentScheduleDto.setTotalPenaltyChargesCharged(
            summary.getTotalPenaltyChargesCharged());
        loanRepaymentScheduleDto.setTotalRepaymentExpected(summary.getTotalExpectedRepayment());
        loanRepaymentScheduleDto.setTotalRepayment(summary.getTotalRepayment());
        loanRepaymentScheduleDto.setTotalOutstanding(summary.getTotalOutstanding());
      }

      loan.getRepaymentScheduleInstallments().forEach(r -> {
        PeriodDto periodDto = new PeriodDto();
        periodDto.setPeriod(r.getInstallmentNumber());
        periodDto.setFromDate(r.getFromDate());
        periodDto.setDueDate(r.getDueDate());
        periodDto.setDaysInPeriod(r.getFromDate() == null ? 0L
            : DateUtil.betweenDay(DateUtils.transferLocalDateToDate(r.getFromDate()),
                DateUtils.transferLocalDateToDate(r.getDueDate()), false));
        periodDto.setObligationsMetOnDate(r.getObligationsMetOnDate());
        periodDto.setComplete(r.getObligationsMet());
        periodDto.setPrincipalDue(Optional.ofNullable(r.getPrincipal()).orElse(BigDecimal.ZERO));
        periodDto.setInterestDue(
            Optional.ofNullable(r.getInterestCharged()).orElse(BigDecimal.ZERO));
        periodDto.setFeeChargesDue(
            Optional.ofNullable(r.getFeeChargesCharged()).orElse(BigDecimal.ZERO));
        periodDto.setPenaltyChargesDue(
            Optional.ofNullable(r.getPenaltyCharges()).orElse(BigDecimal.ZERO));
        periodDto.setTotalDueForPeriod(periodDto.getPrincipalDue().add(periodDto.getInterestDue())
            .add(periodDto.getFeeChargesDue()).add(periodDto.getPenaltyChargesDue()));
        periodDto.setTotalPaidForPeriod(
            Optional.ofNullable(r.getPrincipalCompleted()).orElse(BigDecimal.ZERO)
                .add(Optional.ofNullable(r.getInterestPaid()).orElse(BigDecimal.ZERO))
                .add(Optional.ofNullable(r.getFeeChargesPaid()).orElse(BigDecimal.ZERO))
                .add(Optional.ofNullable(r.getPenaltyChargesPaid()).orElse(BigDecimal.ZERO)));
        periodDto.setTotalOutstandingForPeriod(
            periodDto.getTotalDueForPeriod().subtract(periodDto.getTotalPaidForPeriod()));

        loanRepaymentScheduleDto.getPeriods().add(periodDto);
      });

      loanRepaymentScheduleDto.setLoanTermInDays(
          loanRepaymentScheduleDto.getPeriods().stream().mapToLong(PeriodDto::getDaysInPeriod)
              .sum());

      LinkedList<PeriodDto> periods = loanRepaymentScheduleDto.getPeriods().stream()
          .sorted(Comparator.comparing(PeriodDto::getPeriod))
          .collect(Collectors.toCollection(LinkedList::new));
      for (int i = 0; i < periods.size(); i++) {
        if (i == 0) {
          periods.get(i).setPrincipalLoanBalanceOutstanding(
              loan.getSummary().getTotalPrincipalDisbursed()
                  .subtract(periods.get(i).getPrincipalDue()));
        } else {
          periods.get(i).setPrincipalLoanBalanceOutstanding(
              periods.get(i - 1).getPrincipalLoanBalanceOutstanding()
                  .subtract(periods.get(i).getPrincipalDue()));
        }
      }

      PeriodDto sumPeriod = new PeriodDto();
      sumPeriod.setDueDate(loan.getActualDisbursementDate());
      sumPeriod.setPrincipalDisbursed(loan.getSummary().getTotalPrincipalDisbursed());
      sumPeriod.setPrincipalLoanBalanceOutstanding(sumPeriod.getPrincipalDisbursed());

      if (CollUtil.isEmpty(loan.getCharges())) {
        sumPeriod.setFeeChargesDue(BigDecimal.ZERO);
        sumPeriod.setTotalDueForPeriod(BigDecimal.ZERO);
        sumPeriod.setTotalPaidForPeriod(BigDecimal.ZERO);
        sumPeriod.setTotalOutstandingForPeriod(BigDecimal.ZERO);
      } else {
        sumPeriod.setFeeChargesDue(loan.getCharges().stream()
            .filter(c -> c.isActive() && c.getChargeTime().isTimeOfDisbursement()).map(
                LoanCharge::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add));
        sumPeriod.setTotalDueForPeriod(sumPeriod.getFeeChargesDue());
        sumPeriod.setTotalPaidForPeriod(sumPeriod.getTotalDueForPeriod());
        sumPeriod.setTotalOutstandingForPeriod(BigDecimal.ZERO);
      }

      periods.addFirst(sumPeriod);

      loanRepaymentScheduleDto.setPeriods(periods);
    }

    return loanRepaymentScheduleDto;
  }

  default List<LoanSimpleTransactionDto> getTransactions(Loan loan) {
    List<LoanSimpleTransactionDto> transactions = new ArrayList<>();

    if (CollUtil.isNotEmpty(loan.getLoanTransactions())) {
      loan.getLoanTransactions().forEach(t -> transactions.add(getTransaction(t)));

      for (int i = 0; i < transactions.size(); i++) {
        LoanSimpleTransactionDto loanSimpleTransactionDto = transactions.get(i);
        if (i == 0) {
          if (loanSimpleTransactionDto.getTransactionType() == TransactionType.DISBURSEMENT) {
            loanSimpleTransactionDto.setDebitAmount(loanSimpleTransactionDto.getAmount());
            loanSimpleTransactionDto.setBalance(loanSimpleTransactionDto.getAmount());
          }
        } else {
          LoanSimpleTransactionDto previousLoanSimpleTransactionDto = transactions.get(i - 1);
          if (loanSimpleTransactionDto.getTransactionType()
              == TransactionType.CHARGES_AT_DISBURSEMENT) { // 特殊处理，这种不改变余额
            loanSimpleTransactionDto.setCreditAmount(previousLoanSimpleTransactionDto.getAmount());
            loanSimpleTransactionDto.setBalance(previousLoanSimpleTransactionDto.getAmount());
          } else {
            if (loanSimpleTransactionDto.getTransactionType() == TransactionType.REPAYMENT) {
              loanSimpleTransactionDto.setCreditAmount(loanSimpleTransactionDto.getAmount());
              loanSimpleTransactionDto.setBalance(
                  getBalance(previousLoanSimpleTransactionDto.getBalance(),
                      loanSimpleTransactionDto.getDebitAmount(),
                      loanSimpleTransactionDto.getCreditAmount()));
            } else if (loanSimpleTransactionDto.getTransactionType()
                == TransactionType.INTEREST_APPLIED) {
              loanSimpleTransactionDto.setDebitAmount(loanSimpleTransactionDto.getAmount());
              loanSimpleTransactionDto.setBalance(
                  getBalance(previousLoanSimpleTransactionDto.getBalance(),
                      loanSimpleTransactionDto.getDebitAmount(),
                      loanSimpleTransactionDto.getCreditAmount()));
            }
          }
        }
      }

      // handle reversed transaction
      for (int i = 1; i < transactions.size(); i++) {
        LoanSimpleTransactionDto loanSimpleTransactionDto = transactions.get(i);
        if (loanSimpleTransactionDto.getIsReversed()) {
          if (loanSimpleTransactionDto.getDebitAmount().compareTo(BigDecimal.ZERO) > 0) {
            loanSimpleTransactionDto.setCreditAmount(loanSimpleTransactionDto.getDebitAmount());
          } else if (loanSimpleTransactionDto.getCreditAmount().compareTo(BigDecimal.ZERO) > 0) {
            loanSimpleTransactionDto.setDebitAmount(loanSimpleTransactionDto.getCreditAmount());
          }

          loanSimpleTransactionDto.setBalance(transactions.get(i - 1).getBalance());
        }
      }

      BigDecimal totalInterestAccrual = transactions.stream()
          .filter(t -> t.getTransactionType() == TransactionType.INTEREST_APPLIED)
          .map(LoanSimpleTransactionDto::getInterestPortion)
          .reduce(BigDecimal.ZERO, BigDecimal::add);
      if (loan.getSummary().getTotalInterestCharged().compareTo(totalInterestAccrual) != 0) {
        LoanSimpleTransactionDto loanTransactionDto = new LoanSimpleTransactionDto();
        loanTransactionDto.setDate(LocalDate.now());
        loanTransactionDto.setTransactionType(TransactionType.INTEREST_NOT_ACCRUED_YET);
        loanTransactionDto.setDebitAmount(
            loan.getSummary().getTotalInterestCharged().subtract(totalInterestAccrual));
        LoanSimpleTransactionDto previousLoanSimpleTransactionDto = transactions.getLast();
        loanTransactionDto.setBalance(getBalance(previousLoanSimpleTransactionDto.getBalance(),
            loanTransactionDto.getDebitAmount(), loanTransactionDto.getCreditAmount()));
        transactions.add(loanTransactionDto);
      }

      if (CollUtil.isNotEmpty(loan.getCharges())) {
        BigDecimal disbursementPaidCharge = loan.getCharges().stream()
            .filter(c -> c.isActive() && c.getChargeTime().isDisbursementPaidWithRepayment())
            .map(LoanCharge::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);

        if (disbursementPaidCharge.compareTo(BigDecimal.ZERO) > 0) {
          LoanSimpleTransactionDto loanTransactionDto = new LoanSimpleTransactionDto();
          loanTransactionDto.setDate(LocalDate.now());
          loanTransactionDto.setTransactionType(TransactionType.CHARGE_NOT_ACCRUED_YET);
          loanTransactionDto.setDebitAmount(disbursementPaidCharge);
          LoanSimpleTransactionDto previousLoanSimpleTransactionDto = transactions.getLast();
          loanTransactionDto.setBalance(getBalance(previousLoanSimpleTransactionDto.getBalance(),
              loanTransactionDto.getDebitAmount(), loanTransactionDto.getCreditAmount()));
          transactions.add(loanTransactionDto);
          transactions.add(loanTransactionDto);
        }
      }
    }

    return transactions;
  }

  default LoanSimpleTransactionDto getTransaction(LoanTransaction t) {
    LoanSimpleTransactionDto loanTransactionDto = new LoanSimpleTransactionDto();
    loanTransactionDto.setId(t.getId());
    loanTransactionDto.setDate(t.getTransactionDate());
    loanTransactionDto.setSubmittedOnDate(t.getSubmittedOnDate());
    loanTransactionDto.setType(t.getTypeOf());
    loanTransactionDto.setAmount(t.getAmount());
    loanTransactionDto.setIsReversed(t.isReversed());
    loanTransactionDto.setPrincipalPortion(t.getPrincipalPortion());
    loanTransactionDto.setInterestPortion(t.getInterestPortion());
    loanTransactionDto.setFeeChargesPortion(t.getFeeChargesPortion());
    loanTransactionDto.setPenaltyChargesPortion(t.getPenaltyChargesPortion());
    loanTransactionDto.setOverpaymentPortion(t.getOverPaymentPortion());
    loanTransactionDto.setUnrecognizedIncomePortion(t.getUnrecognizedIncomePortion());
    loanTransactionDto.setOutstandingLoanBalance(t.getOutstandingLoanBalance());

    if (t.getPaymentDetail() != null) {
      loanTransactionDto.setReceiptNumber(t.getPaymentDetail().getReceiptNumber());
      loanTransactionDto.setCheque(t.getPaymentDetail().getCheckNumber());
      loanTransactionDto.setPaymentChannel(t.getPaymentDetail().getPaymentType().getName());
    }

    loanTransactionDto.setTransactionType(getTransactionType(t));

    return loanTransactionDto;
  }

  default TransactionType getTransactionType(LoanTransaction loanTransaction) {
    return switch (loanTransaction.getTypeOf()) {
      case DISBURSEMENT -> TransactionType.DISBURSEMENT;
      case REPAYMENT -> TransactionType.REPAYMENT;
      case REPAYMENT_AT_DISBURSEMENT -> {
        if (loanTransaction.getFeeChargesPortion() != null) {
          yield TransactionType.CHARGES_AT_DISBURSEMENT;
        } else {
          yield null;
        }
      }
      case ACCRUAL -> {
        if (loanTransaction.getInterestPortion() != null) {
          yield TransactionType.INTEREST_APPLIED;
        } else {
          yield null;
        }
      }
      default -> null;
    };
  }

  default BigDecimal getBalance(BigDecimal balance, BigDecimal debitAmount,
      BigDecimal creditAmount) {
    return balance.add(debitAmount).subtract(creditAmount);
  }
}
