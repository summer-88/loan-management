package com.lipalater.loan.app.accounting.handler;

import com.lipalater.loan.domain.accounting.repository.AccrualRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.data.LoanChargeData;
import com.lipalater.loan.domain.loan.account.data.LoanInstallmentChargeData;
import com.lipalater.loan.domain.loan.account.data.LoanScheduleAccrualData;
import com.lipalater.loan.domain.loan.account.data.LoanTransactionData;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanTransaction;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.comp.MoneyHelper;
import com.lipalater.loan.domain.loan.product.service.LoanEnumerations;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.data.LoanSchedulePeriodData;
import com.lipalater.loan.infrastructure.util.JdbcSupport;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AddPeriodicAccrualCommandHandler { // 非普通的Command，为了使事务生效而增加

  private final AccrualRepository accrualRepository;

  private final LoanRepository loanRepository;

  @Transactional
  public void addPeriodicAccruals(
      LocalDate tillDate, Long loanId, List<LoanScheduleAccrualData> loanScheduleAccrualDatas) {
    Loan loan = loanRepository.find(loanId)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN, loanId));

    boolean firstTime = true;
    LocalDate accruredTill = null;
    List<LoanChargeData> chargeData = accrualRepository.retrieveLoanChargesForAccrual(loanId);
    chargeData = accrualRepository.updateLoanChargesWithUnrecognizedIncome(loanId, chargeData);
    chargeData = chargeData.stream().map(c -> {
      if (c.isInstallmentFee()) {
        return new LoanChargeData(c, retrieveInstallmentLoanChargesForAccrual(c.getId()));
      } else {
        return c;
      }
    }).toList();

    List<LoanSchedulePeriodData> loanWaiverScheduleData = new ArrayList<>(1);
    List<LoanTransactionData> loanWaiverTansactionData = new ArrayList<>(1);

    for (LoanScheduleAccrualData accrualData : loanScheduleAccrualDatas) {
      if (accrualData.getWaivedInterestIncome() != null && loanWaiverScheduleData.isEmpty()) {
        loanWaiverScheduleData = loan.getRepaymentScheduleInstallments().stream()
            .filter(r -> r.getInterestWaived() != null).map(
                r -> LoanSchedulePeriodData.repaymentPeriodWithPayments(loanId,
                    r.getInstallmentNumber(), null, r.getDueDate(), null, false,
                    null, null, null, null, null,
                    null, null, r.getInterestWaived(), null, null, null,
                    null, null, null, null, null, null,
                    null, null, null, null, null,
                    null, null, null, null, null,
                    null, null)).sorted(
                Comparator.comparing(LoanSchedulePeriodData::getPeriod)).toList();

        loanWaiverTansactionData = loan.getLoanTransactions().stream().filter(
            LoanTransaction::isInterestWaiver).map(r ->
            new LoanTransactionData(r.getId(), LoanEnumerations.transactionType(r.getTypeOf()),
                r.getDateOf(), r.getAmount(), null,
                JdbcSupport.defaultToNullIfZero(r.getPrincipalPortion()),
                JdbcSupport.defaultToNullIfZero(r.getInterestPortion()),
                JdbcSupport.defaultToNullIfZero(r.getFeeChargesPortion()),
                JdbcSupport.defaultToNullIfZero(r.getPenaltyChargesPortion()),
                JdbcSupport.defaultToNullIfZero(r.getOverPaymentPortion()),
                JdbcSupport.defaultToNullIfZero(r.getUnrecognizedIncomePortion()),
                JdbcSupport.defaultToNullIfZero(r.getOutstandingLoanBalance()), false)
        ).sorted(Comparator.comparing(LoanTransactionData::dateOf)
            .thenComparing(LoanTransactionData::idOf).reversed()).toList();
      }

      if (accrualData.getDueDateAsLocaldate().isAfter(tillDate)) {
        if (accruredTill == null || firstTime) {
          accruredTill = accrualData.getAccruedTill();
          firstTime = false;
        }
        if (accruredTill == null || accruredTill.isBefore(tillDate)) {
          updateCharges(chargeData, accrualData, accrualData.getFromDateAsLocaldate(), tillDate);
          updateInterestIncome(accrualData, loanWaiverTansactionData, loanWaiverScheduleData,
              tillDate);
          addAccrualTillSpecificDate(tillDate, accrualData);
        }
      } else {
        updateCharges(chargeData, accrualData, accrualData.getFromDateAsLocaldate(),
            accrualData.getDueDateAsLocaldate());
        updateInterestIncome(accrualData, loanWaiverTansactionData, loanWaiverScheduleData,
            tillDate);
        addAccrualAccounting(accrualData);
        accruredTill = accrualData.getDueDateAsLocaldate();
      }
    }
  }

  private Collection<LoanInstallmentChargeData> retrieveInstallmentLoanChargesForAccrual(
      Long loanChargeId) {
    List<LoanInstallmentChargeData> chargeDatas = accrualRepository.retrieveInstallmentLoanChargesForAccrual(
        loanChargeId);
    final Map<Integer, LoanInstallmentChargeData> installmentChargeDatas = new HashMap<>();
    for (LoanInstallmentChargeData installmentChargeData : chargeDatas) {
      installmentChargeDatas.put(installmentChargeData.getInstallmentNumber(),
          installmentChargeData);
    }
    chargeDatas = accrualRepository.updateInstallmentLoanChargesWithUnrecognizedIncome(loanChargeId,
        installmentChargeDatas);
    for (LoanInstallmentChargeData installmentChargeData : chargeDatas) {
      installmentChargeDatas.put(installmentChargeData.getInstallmentNumber(),
          installmentChargeData);
    }
    return installmentChargeDatas.values();
  }

  private void updateCharges(List<LoanChargeData> chargesData, LoanScheduleAccrualData accrualData,
      LocalDate startDate, LocalDate endDate) {
    final Map<LoanChargeData, BigDecimal> applicableCharges = new HashMap<>();
    BigDecimal dueDateFeeIncome = BigDecimal.ZERO;
    BigDecimal dueDatePenaltyIncome = BigDecimal.ZERO;
    for (LoanChargeData loanCharge : chargesData) {
      BigDecimal chargeAmount = BigDecimal.ZERO;
      if (loanCharge.getDueDate() == null) {
        if (loanCharge.isInstallmentFee() && accrualData.getDueDateAsLocaldate().isEqual(endDate)) {
          Collection<LoanInstallmentChargeData> installmentData = loanCharge.getInstallmentChargeData();
          for (LoanInstallmentChargeData installmentChargeData : installmentData) {

            if (installmentChargeData.getInstallmentNumber()
                .equals(accrualData.getInstallmentNumber())) {
              BigDecimal accruableForInstallment = installmentChargeData.getAmount();
              if (installmentChargeData.getAmountUnrecognized() != null) {
                accruableForInstallment = accruableForInstallment.subtract(
                    installmentChargeData.getAmountUnrecognized());
              }
              chargeAmount = accruableForInstallment;
              boolean canAddCharge = chargeAmount.compareTo(BigDecimal.ZERO) > 0;
              if (canAddCharge && (installmentChargeData.getAmountAccrued() == null
                  || chargeAmount.compareTo(installmentChargeData.getAmountAccrued()) != 0)) {
                BigDecimal amountForAccrual = chargeAmount;
                if (installmentChargeData.getAmountAccrued() != null) {
                  amountForAccrual = chargeAmount.subtract(
                      installmentChargeData.getAmountAccrued());
                }
                applicableCharges.put(loanCharge, amountForAccrual);
                BigDecimal amountAccrued = chargeAmount;
                if (loanCharge.getAmountAccrued() != null) {
                  amountAccrued = amountAccrued.add(loanCharge.getAmountAccrued());
                }
                loanCharge.updateAmountAccrued(amountAccrued);
              }
              break;
            }
          }
        }
      } else if (loanCharge.getDueDate().isAfter(startDate) && !loanCharge.getDueDate()
          .isAfter(endDate)) {
        chargeAmount = loanCharge.getAmount();
        if (loanCharge.getAmountUnrecognized() != null) {
          chargeAmount = chargeAmount.subtract(loanCharge.getAmountUnrecognized());
        }
        boolean canAddCharge = chargeAmount.compareTo(BigDecimal.ZERO) > 0;
        if (canAddCharge && (loanCharge.getAmountAccrued() == null
            || chargeAmount.compareTo(loanCharge.getAmountAccrued()) != 0)) {
          BigDecimal amountForAccrual = chargeAmount;
          if (loanCharge.getAmountAccrued() != null) {
            amountForAccrual = chargeAmount.subtract(loanCharge.getAmountAccrued());
          }
          applicableCharges.put(loanCharge, amountForAccrual);
        }
      }

      if (loanCharge.isPenalty()) {
        dueDatePenaltyIncome = dueDatePenaltyIncome.add(chargeAmount);
      } else {
        dueDateFeeIncome = dueDateFeeIncome.add(chargeAmount);
      }
    }

    if (dueDateFeeIncome.compareTo(BigDecimal.ZERO) == 0) {
      dueDateFeeIncome = null;
    }

    if (dueDatePenaltyIncome.compareTo(BigDecimal.ZERO) == 0) {
      dueDatePenaltyIncome = null;
    }

    accrualData.updateChargeDetails(applicableCharges, dueDateFeeIncome, dueDatePenaltyIncome);
  }

  private void updateInterestIncome(final LoanScheduleAccrualData accrualData,
      List<LoanTransactionData> loanWaiverTansactions,
      List<LoanSchedulePeriodData> loanSchedulePeriodDatas,
      final LocalDate tillDate) {

    BigDecimal interestIncome = BigDecimal.ZERO;
    if (accrualData.getInterestIncome() != null) {
      interestIncome = accrualData.getInterestIncome();
    }
    if (accrualData.getWaivedInterestIncome() != null) {
      BigDecimal recognized = BigDecimal.ZERO;
      BigDecimal unrecognized = BigDecimal.ZERO;
      BigDecimal remainingAmt = BigDecimal.ZERO;
      Collection<LoanTransactionData> loanTransactionDatas = new ArrayList<>();

      for (LoanTransactionData loanTransactionData : loanWaiverTansactions) {
        if (!loanTransactionData.dateOf().isAfter(accrualData.getFromDateAsLocaldate())
            || (loanTransactionData.dateOf().isAfter(accrualData.getFromDateAsLocaldate())
            && !loanTransactionData.dateOf().isAfter(accrualData.getDueDateAsLocaldate())
            && !loanTransactionData.dateOf().isAfter(tillDate))) {
          loanTransactionDatas.add(loanTransactionData);
        }
      }

      Iterator<LoanTransactionData> iterator = loanTransactionDatas.iterator();
      for (LoanSchedulePeriodData loanSchedulePeriodData : loanSchedulePeriodDatas) {
        if (recognized.compareTo(BigDecimal.ZERO) <= 0
            && unrecognized.compareTo(BigDecimal.ZERO) <= 0 && iterator.hasNext()) {
          LoanTransactionData loanTransactionData = iterator.next();
          recognized = recognized.add(loanTransactionData.getInterestPortion());
          unrecognized = unrecognized.add(loanTransactionData.getUnrecognizedIncomePortion());
        }
        if (loanSchedulePeriodData.periodDueDate().isBefore(accrualData.getDueDateAsLocaldate())) {
          remainingAmt = remainingAmt.add(loanSchedulePeriodData.interestWaived());
          if (recognized.compareTo(remainingAmt) > 0) {
            recognized = recognized.subtract(remainingAmt);
            remainingAmt = BigDecimal.ZERO;
          } else {
            remainingAmt = remainingAmt.subtract(recognized);
            recognized = BigDecimal.ZERO;
            if (unrecognized.compareTo(remainingAmt) >= 0) {
              unrecognized = unrecognized.subtract(remainingAmt);
              remainingAmt = BigDecimal.ZERO;
            } else if (iterator.hasNext()) {
              remainingAmt = remainingAmt.subtract(unrecognized);
              unrecognized = BigDecimal.ZERO;
            }
          }

        }
      }

      BigDecimal interestWaived = accrualData.getWaivedInterestIncome();
      if (interestWaived.compareTo(recognized) > 0) {
        interestIncome = interestIncome.subtract(interestWaived.subtract(recognized));
      }
    }

    accrualData.updateAccruableIncome(interestIncome);
  }

  private void addAccrualTillSpecificDate(LocalDate tillDate, LoanScheduleAccrualData accrualData) {
    LocalDate interestStartDate = accrualData.getFromDateAsLocaldate();
    if (accrualData.getInterestCalculatedFrom() != null
        && accrualData.getFromDateAsLocaldate().isBefore(accrualData.getInterestCalculatedFrom())) {
      if (accrualData.getInterestCalculatedFrom().isBefore(accrualData.getDueDateAsLocaldate())) {
        interestStartDate = accrualData.getInterestCalculatedFrom();
      } else {
        interestStartDate = accrualData.getDueDateAsLocaldate();
      }
    }

    int totalNumberOfDays = Math.toIntExact(
        ChronoUnit.DAYS.between(interestStartDate, accrualData.getDueDateAsLocaldate()));
    LocalDate startDate = accrualData.getFromDateAsLocaldate();
    if (accrualData.getInterestCalculatedFrom() != null && startDate.isBefore(
        accrualData.getInterestCalculatedFrom())) {
      if (accrualData.getInterestCalculatedFrom().isBefore(tillDate)) {
        startDate = accrualData.getInterestCalculatedFrom();
      } else {
        startDate = tillDate;
      }
    }
    int daysToBeAccrued = Math.toIntExact(ChronoUnit.DAYS.between(startDate, tillDate));
    double interestPerDay = accrualData.getAccruableIncome().doubleValue() / totalNumberOfDays;
    BigDecimal amount = BigDecimal.ZERO;
    BigDecimal interestportion = null;
    BigDecimal feeportion = accrualData.getDueDateFeeIncome();
    BigDecimal penaltyportion = accrualData.getDueDatePenaltyIncome();
    if (daysToBeAccrued >= totalNumberOfDays) {
      interestportion = accrualData.getAccruableIncome();
    } else {
      double interest = interestPerDay * daysToBeAccrued;
      interestportion = BigDecimal.valueOf(interest);
    }
    interestportion = interestportion.setScale(accrualData.getCurrencyData().getDecimalPlaces(),
        MoneyHelper.getRoundingMode());

    BigDecimal totalAccInterest = accrualData.getAccruedInterestIncome();
    BigDecimal totalAccPenalty = accrualData.getAccruedPenaltyIncome();
    BigDecimal totalAccFee = accrualData.getAccruedFeeIncome();

    if (interestportion != null) {
      if (totalAccInterest == null) {
        totalAccInterest = BigDecimal.ZERO;
      }
      interestportion = interestportion.subtract(totalAccInterest);
      amount = amount.add(interestportion);
      totalAccInterest = totalAccInterest.add(interestportion);
      if (interestportion.compareTo(BigDecimal.ZERO) == 0) {
        interestportion = null;
      }
    }
    if (feeportion != null) {
      if (totalAccFee == null) {
        totalAccFee = BigDecimal.ZERO;
      }
      feeportion = feeportion.subtract(totalAccFee);
      amount = amount.add(feeportion);
      totalAccFee = totalAccFee.add(feeportion);
      if (feeportion.compareTo(BigDecimal.ZERO) == 0) {
        feeportion = null;
      }
    }

    if (penaltyportion != null) {
      if (totalAccPenalty == null) {
        totalAccPenalty = BigDecimal.ZERO;
      }
      penaltyportion = penaltyportion.subtract(totalAccPenalty);
      amount = amount.add(penaltyportion);
      totalAccPenalty = totalAccPenalty.add(penaltyportion);
      if (penaltyportion.compareTo(BigDecimal.ZERO) == 0) {
        penaltyportion = null;
      }
    }
    if (amount.compareTo(BigDecimal.ZERO) > 0) {
      addAccrualAccounting(accrualData, amount, interestportion, totalAccInterest, feeportion,
          totalAccFee, penaltyportion,
          totalAccPenalty, tillDate);
    }
  }

  public void addAccrualAccounting(LoanScheduleAccrualData scheduleAccrualData) {
    BigDecimal amount = BigDecimal.ZERO;
    BigDecimal interestportion = null;
    BigDecimal totalAccInterest = null;
    if (scheduleAccrualData.getAccruableIncome() != null) {
      interestportion = scheduleAccrualData.getAccruableIncome();
      totalAccInterest = interestportion;
      if (scheduleAccrualData.getAccruedInterestIncome() != null) {
        interestportion = interestportion.subtract(scheduleAccrualData.getAccruedInterestIncome());
      }
      amount = amount.add(interestportion);
      if (interestportion.compareTo(BigDecimal.ZERO) == 0) {
        interestportion = null;
      }
    }

    BigDecimal feeportion = null;
    BigDecimal totalAccFee = null;
    if (scheduleAccrualData.getDueDateFeeIncome() != null) {
      feeportion = scheduleAccrualData.getDueDateFeeIncome();
      totalAccFee = feeportion;
      if (scheduleAccrualData.getAccruedFeeIncome() != null) {
        feeportion = feeportion.subtract(scheduleAccrualData.getAccruedFeeIncome());
      }
      amount = amount.add(feeportion);
      if (feeportion.compareTo(BigDecimal.ZERO) == 0) {
        feeportion = null;
      }
    }

    BigDecimal penaltyportion = null;
    BigDecimal totalAccPenalty = null;
    if (scheduleAccrualData.getDueDatePenaltyIncome() != null) {
      penaltyportion = scheduleAccrualData.getDueDatePenaltyIncome();
      totalAccPenalty = penaltyportion;
      if (scheduleAccrualData.getAccruedPenaltyIncome() != null) {
        penaltyportion = penaltyportion.subtract(scheduleAccrualData.getAccruedPenaltyIncome());
      }
      amount = amount.add(penaltyportion);
      if (penaltyportion.compareTo(BigDecimal.ZERO) == 0) {
        penaltyportion = null;
      }
    }
    if (amount.compareTo(BigDecimal.ZERO) > 0) {
      addAccrualAccounting(scheduleAccrualData, amount, interestportion, totalAccInterest,
          feeportion, totalAccFee, penaltyportion,
          totalAccPenalty, scheduleAccrualData.getDueDateAsLocaldate());
    }
  }

  private void addAccrualAccounting(LoanScheduleAccrualData scheduleAccrualData, BigDecimal amount,
      BigDecimal interestportion,
      BigDecimal totalAccInterest, BigDecimal feeportion, BigDecimal totalAccFee,
      BigDecimal penaltyportion,
      BigDecimal totalAccPenalty, LocalDate accruedTill) {

  }
}
