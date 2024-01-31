package com.lipalater.loan.domain.accounting.service;

import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.model.PaymentDetail;
import com.lipalater.loan.domain.accounting.model.ProductToGLAccountMapping;
import com.lipalater.loan.domain.accounting.repository.FinancialActivityAccountRepository;
import com.lipalater.loan.domain.accounting.repository.GLClosureRepository;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.accounting.repository.PaymentDetailRepository;
import com.lipalater.loan.domain.accounting.repository.ProductToGLAccountMappingRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.domain.loan.transaction.repository.LoanTransactionRepository;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.accounting.enums.AccrualAccountsForLoan;
import com.lipalater.loan.dto.accounting.enums.CashAccountsForLoan;
import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.account.ChargePaymentDTO;
import com.lipalater.loan.dto.loan.account.LoanDTO;
import com.lipalater.loan.dto.loan.account.LoanTransactionDTO;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

@Service("accrualBasedAccountingProcessorForLoan")
@RequiredArgsConstructor
public class AccrualBasedAccountingProcessorForLoan implements AccountingProcessorForLoan {

  public static final String LOAN_TRANSACTION_IDENTIFIER = "L";
  private final GLClosureRepository glClosureRepository;
  private final OfficeRepository officeRepository;
  private final FinancialActivityAccountRepository financialActivityAccountRepository;
  private final ProductToGLAccountMappingRepository productToGLAccountMappingRepository;
  private final LoanTransactionRepository transactionRepository;
  private final JournalEntryRepository journalEntryRepository;
  private final PaymentDetailRepository paymentDetailRepository;

  @Override
  public void createJournalEntriesForLoan(LoanDTO loanDTO) {
    GLClosure latestGLClosure = glClosureRepository.findFirstByOfficeIdOrderByClosingDateDesc(
        loanDTO.getOfficeId());
    Office office = officeRepository.find(loanDTO.getOfficeId())
        .orElseThrow(() -> ExceptionFactory.notFound(
            EntityName.ACCRUAL, loanDTO.getOfficeId()));

    for (LoanTransactionDTO loanTransactionDTO : loanDTO.getNewLoanTransactions()) {
      LocalDate transactionDate = loanTransactionDTO.getTransactionDate();
      if (latestGLClosure != null) {
        Assert.isTrue(latestGLClosure.getClosingDate().isBefore(transactionDate),
            "Journal entry cannot be made prior to last account closing date for the branch");
      }

      if (loanTransactionDTO.getTransactionType().isDisbursement()) {
        createJournalEntriesForDisbursements(loanDTO, loanTransactionDTO, office);
      }

      if (loanTransactionDTO.getTransactionType().isAccrual()) {
        createJournalEntriesForAccruals(loanDTO, loanTransactionDTO, office);
      } else if (loanTransactionDTO.getTransactionType().isRepaymentType()
          || loanTransactionDTO.getTransactionType().isRepaymentAtDisbursement()
          || loanTransactionDTO.getTransactionType().isChargePayment()) {
        createJournalEntriesForRepaymentsAndWriteOffs(loanDTO, loanTransactionDTO, office, false,
            loanTransactionDTO.getTransactionType().isRepaymentAtDisbursement());
      } else if (loanTransactionDTO.getTransactionType().isRecoveryRepayment()) {
        createJournalEntriesForRecoveryRepayments(loanDTO, loanTransactionDTO, office);
      } else if (loanTransactionDTO.getTransactionType().isRefund()) {
        createJournalEntriesForRefund(loanDTO, loanTransactionDTO, office);
      } else if (loanTransactionDTO.getTransactionType().isCreditBalanceRefund()) {
        createJournalEntriesForCreditBalanceRefund(loanDTO, loanTransactionDTO, office);
      } else if ((loanTransactionDTO.getTransactionType().isWriteOff()
          || loanTransactionDTO.getTransactionType().isWaiveInterest()
          || loanTransactionDTO.getTransactionType().isWaiveCharges())) {
        createJournalEntriesForRepaymentsAndWriteOffs(loanDTO, loanTransactionDTO, office, true,
            false);
      } else if (loanTransactionDTO.getTransactionType().isRefundForActiveLoans()) {
        createJournalEntriesForRefundForActiveLoan(loanDTO, loanTransactionDTO, office);
      }
    }
  }

  private void createJournalEntriesForDisbursements(LoanDTO loanDTO,
      LoanTransactionDTO loanTransactionDTO,
      Office office) {

    // loan properties
    final Long loanProductId = loanDTO.getLoanProductId();
    final Long loanId = loanDTO.getLoanId();
    final String currencyCode = loanDTO.getCurrencyCode();

    // transaction properties
    final String transactionId = loanTransactionDTO.getTransactionId();
    final LocalDate transactionDate = loanTransactionDTO.getTransactionDate();
    final BigDecimal disbursalAmount = loanTransactionDTO.getAmount();
    final boolean isReversed = loanTransactionDTO.isReversed();
    final Long paymentTypeId = loanTransactionDTO.getPaymentTypeId();
    final Long paymentDetailId = loanTransactionDTO.getPaymentDetailId();

    // create journal entries for the disbursement (or disbursement
    // reversal)
    if (loanTransactionDTO.isLoanToLoanTransfer()) {
      createAccrualBasedJournalEntriesAndReversalsForLoan(office, currencyCode,
          AccrualAccountsForLoan.LOAN_PORTFOLIO.getValue(),
          FinancialActivityType.financialActivityTypeCodeMap.get(
              FinancialActivityType.ASSET_TRANSFER), loanProductId,
          paymentTypeId, loanId, transactionId, transactionDate, disbursalAmount, isReversed,
          paymentDetailId);
    } else if (loanTransactionDTO.isAccountTransfer()) {
      createAccrualBasedJournalEntriesAndReversalsForLoan(office, currencyCode,
          AccrualAccountsForLoan.LOAN_PORTFOLIO.getValue(),
          FinancialActivityType.financialActivityTypeCodeMap.get(
              FinancialActivityType.LIABILITY_TRANSFER), loanProductId,
          paymentTypeId, loanId, transactionId, transactionDate, disbursalAmount, isReversed,
          paymentDetailId);
    } else {
      createAccrualBasedJournalEntriesAndReversalsForLoan(office, currencyCode,
          AccrualAccountsForLoan.LOAN_PORTFOLIO.getValue(),
          AccrualAccountsForLoan.FUND_SOURCE.getValue(), loanProductId,
          paymentTypeId, loanId, transactionId, transactionDate, disbursalAmount, isReversed,
          paymentDetailId);
    }
  }

  private void createJournalEntriesForAccruals(final LoanDTO loanDTO,
      final LoanTransactionDTO loanTransactionDTO, final Office office) {
    // loan properties
    final Long loanProductId = loanDTO.getLoanProductId();
    final Long loanId = loanDTO.getLoanId();
    final String currencyCode = loanDTO.getCurrencyCode();

    // transaction properties
    final String transactionId = loanTransactionDTO.getTransactionId();
    final LocalDate transactionDate = loanTransactionDTO.getTransactionDate();
    final BigDecimal interestAmount = loanTransactionDTO.getInterest();
    final BigDecimal feesAmount = loanTransactionDTO.getFees();
    final BigDecimal penaltiesAmount = loanTransactionDTO.getPenalties();
    final boolean isReversed = loanTransactionDTO.isReversed();
    final Long paymentTypeId = loanTransactionDTO.getPaymentTypeId();
    final Long paymentDetailId = loanTransactionDTO.getPaymentDetailId();

    // create journal entries for recognizing interest (or reversal)
    if (interestAmount != null && interestAmount.compareTo(BigDecimal.ZERO) != 0) {
      createAccrualBasedJournalEntriesAndReversalsForLoan(office, currencyCode,
          AccrualAccountsForLoan.INTEREST_RECEIVABLE.getValue(),
          AccrualAccountsForLoan.INTEREST_ON_LOANS.getValue(),
          loanProductId, paymentTypeId, loanId, transactionId, transactionDate, interestAmount,
          isReversed, paymentDetailId);
    }
    // create journal entries for the fees application (or reversal)
    if (feesAmount != null && feesAmount.compareTo(BigDecimal.ZERO) != 0) {
      createAccrualBasedJournalEntriesAndReversalsForLoanCharges(office, currencyCode,
          AccrualAccountsForLoan.FEES_RECEIVABLE.getValue(),
          AccrualAccountsForLoan.INCOME_FROM_FEES.getValue(), loanProductId,
          loanId, transactionId, transactionDate, feesAmount, isReversed,
          loanTransactionDTO.getFeePayments(), paymentDetailId);
    }
    // create journal entries for the penalties application (or reversal)
    if (penaltiesAmount != null && penaltiesAmount.compareTo(BigDecimal.ZERO) != 0) {
      createAccrualBasedJournalEntriesAndReversalsForLoanCharges(office, currencyCode,
          AccrualAccountsForLoan.PENALTIES_RECEIVABLE.getValue(),
          AccrualAccountsForLoan.INCOME_FROM_PENALTIES.getValue(),
          loanProductId, loanId, transactionId, transactionDate, penaltiesAmount, isReversed,
          loanTransactionDTO.getPenaltyPayments(), paymentDetailId);
    }
  }

  private void createJournalEntriesForRepaymentsAndWriteOffs(final LoanDTO loanDTO,
      final LoanTransactionDTO loanTransactionDTO,
      final Office office, final boolean writeOff, final boolean isIncomeFromFee) {
    // loan properties
    final Long loanProductId = loanDTO.getLoanProductId();
    final Long loanId = loanDTO.getLoanId();
    final String currencyCode = loanDTO.getCurrencyCode();

    // transaction properties
    final String transactionId = loanTransactionDTO.getTransactionId();
    final LocalDate transactionDate = loanTransactionDTO.getTransactionDate();
    final BigDecimal principalAmount = loanTransactionDTO.getPrincipal();
    final BigDecimal interestAmount = loanTransactionDTO.getInterest();
    final BigDecimal feesAmount = loanTransactionDTO.getFees();
    final BigDecimal penaltiesAmount = loanTransactionDTO.getPenalties();
    final BigDecimal overPaymentAmount = loanTransactionDTO.getOverPayment();
    final Long paymentTypeId = loanTransactionDTO.getPaymentTypeId();
    final Long paymentDetailId = loanTransactionDTO.getPaymentDetailId();
    final boolean isReversal = loanTransactionDTO.isReversed();

    BigDecimal totalDebitAmount = new BigDecimal(0);

    Map<GLAccount, BigDecimal> accountMap = new HashMap<>();

    // handle principal payment or writeOff (and reversals)
    if (principalAmount != null && principalAmount.compareTo(BigDecimal.ZERO) != 0) {
      totalDebitAmount = totalDebitAmount.add(principalAmount);
      GLAccount account = getLinkedGLAccountForLoanProduct(loanProductId,
          AccrualAccountsForLoan.LOAN_PORTFOLIO.getValue(), paymentTypeId);
      accountMap.put(account, principalAmount);
    }

    // handle interest payment of writeOff (and reversals)
    if (interestAmount != null && interestAmount.compareTo(BigDecimal.ZERO) != 0) {
      totalDebitAmount = totalDebitAmount.add(interestAmount);
      GLAccount account = getLinkedGLAccountForLoanProduct(loanProductId,
          AccrualAccountsForLoan.INTEREST_RECEIVABLE.getValue(), paymentTypeId);
      if (accountMap.containsKey(account)) {
        BigDecimal amount = accountMap.get(account).add(interestAmount);
        accountMap.put(account, amount);
      } else {
        accountMap.put(account, interestAmount);
      }
    }

    // handle fees payment of writeOff (and reversals)
    if (feesAmount != null && feesAmount.compareTo(BigDecimal.ZERO) != 0) {

      totalDebitAmount = totalDebitAmount.add(feesAmount);

      if (isIncomeFromFee) {
        createCreditJournalEntryOrReversalForLoanCharges(office, currencyCode,
            AccrualAccountsForLoan.INCOME_FROM_FEES.getValue(), loanProductId, loanId,
            transactionId, transactionDate,
            feesAmount, isReversal, loanTransactionDTO.getFeePayments(), paymentDetailId);
      } else {
        GLAccount account = getLinkedGLAccountForLoanProduct(loanProductId,
            AccrualAccountsForLoan.FEES_RECEIVABLE.getValue(), paymentTypeId);
        if (accountMap.containsKey(account)) {
          BigDecimal amount = accountMap.get(account).add(feesAmount);
          accountMap.put(account, amount);
        } else {
          accountMap.put(account, feesAmount);
        }
      }
    }

    // handle penalties payment of writeOff (and reversals)
    if (penaltiesAmount != null && penaltiesAmount.compareTo(BigDecimal.ZERO) != 0) {
      totalDebitAmount = totalDebitAmount.add(penaltiesAmount);
      if (isIncomeFromFee) {
        GLAccount account = getLinkedGLAccountForLoanProduct(loanProductId,
            AccrualAccountsForLoan.INCOME_FROM_PENALTIES.getValue(), paymentTypeId);
        if (accountMap.containsKey(account)) {
          BigDecimal amount = accountMap.get(account).add(penaltiesAmount);
          accountMap.put(account, amount);
        } else {
          accountMap.put(account, penaltiesAmount);
        }
      } else {
        GLAccount account = getLinkedGLAccountForLoanProduct(loanProductId,
            AccrualAccountsForLoan.PENALTIES_RECEIVABLE.getValue(), paymentTypeId);
        if (accountMap.containsKey(account)) {
          BigDecimal amount = accountMap.get(account).add(penaltiesAmount);
          accountMap.put(account, amount);
        } else {
          accountMap.put(account, penaltiesAmount);
        }
      }
    }

    if (overPaymentAmount != null && overPaymentAmount.compareTo(BigDecimal.ZERO) != 0) {
      totalDebitAmount = totalDebitAmount.add(overPaymentAmount);
      GLAccount account = getLinkedGLAccountForLoanProduct(loanProductId,
          AccrualAccountsForLoan.OVERPAYMENT.getValue(),
          paymentTypeId);
      if (accountMap.containsKey(account)) {
        BigDecimal amount = accountMap.get(account).add(overPaymentAmount);
        accountMap.put(account, amount);
      } else {
        accountMap.put(account, overPaymentAmount);
      }
    }

    for (Map.Entry<GLAccount, BigDecimal> entry : accountMap.entrySet()) {
      createCreditJournalEntryOrReversalForLoan(office, currencyCode, loanId,
          transactionId, transactionDate,
          entry.getValue(), isReversal, entry.getKey(), paymentDetailId);
    }
    /**
     * Single DEBIT transaction for write-offs or Repayments (and their reversals)
     ***/
    if (totalDebitAmount.compareTo(BigDecimal.ZERO) != 0) {
      if (writeOff) {
        createDebitJournalEntryOrReversalForLoan(office, currencyCode,
            AccrualAccountsForLoan.LOSSES_WRITTEN_OFF.getValue(), loanProductId, paymentTypeId,
            loanId, transactionId,
            transactionDate, totalDebitAmount, isReversal, paymentDetailId);
      } else {
        if (loanTransactionDTO.isLoanToLoanTransfer()) {
          createDebitJournalEntryOrReversalForLoan(office, currencyCode,
              FinancialActivityType.financialActivityTypeCodeMap.get(
                  FinancialActivityType.ASSET_TRANSFER),
              loanProductId, paymentTypeId, loanId, transactionId, transactionDate,
              totalDebitAmount, isReversal, paymentDetailId);
        } else if (loanTransactionDTO.isAccountTransfer()) {
          createDebitJournalEntryOrReversalForLoan(office, currencyCode,
              FinancialActivityType.financialActivityTypeCodeMap.get(
                  FinancialActivityType.LIABILITY_TRANSFER), loanProductId, paymentTypeId, loanId,
              transactionId,
              transactionDate, totalDebitAmount, isReversal, paymentDetailId);
        } else {
          if (loanTransactionDTO.getTransactionType().isGoodwillCredit()) {
            createDebitJournalEntryOrReversalForLoan(office, currencyCode,
                AccrualAccountsForLoan.GOODWILL_CREDIT.getValue(), loanProductId, paymentTypeId,
                loanId, transactionId,
                transactionDate, totalDebitAmount, isReversal, paymentDetailId);

          } else {
            createDebitJournalEntryOrReversalForLoan(office, currencyCode,
                AccrualAccountsForLoan.FUND_SOURCE.getValue(), loanProductId, paymentTypeId, loanId,
                transactionId,
                transactionDate, totalDebitAmount, isReversal, paymentDetailId);
          }
        }
      }
    }
  }

  /**
   * Create a single Debit to fund source and a single credit to "Income from Recovery"
   * <p>
   * In case the loan transaction is a reversal, all debits are turned into credits and vice versa
   */
  private void createJournalEntriesForRecoveryRepayments(final LoanDTO loanDTO,
      final LoanTransactionDTO loanTransactionDTO,
      final Office office) {
    // loan properties
    final Long loanProductId = loanDTO.getLoanProductId();
    final Long loanId = loanDTO.getLoanId();
    final String currencyCode = loanDTO.getCurrencyCode();

    // transaction properties
    final String transactionId = loanTransactionDTO.getTransactionId();
    final LocalDate transactionDate = loanTransactionDTO.getTransactionDate();
    final BigDecimal amount = loanTransactionDTO.getAmount();
    final boolean isReversal = loanTransactionDTO.isReversed();
    final Long paymentTypeId = loanTransactionDTO.getPaymentTypeId();
    final Long paymentDetailId = loanTransactionDTO.getPaymentDetailId();

    createAccrualBasedJournalEntriesAndReversalsForLoan(office, currencyCode,
        AccrualAccountsForLoan.FUND_SOURCE.getValue(),
        AccrualAccountsForLoan.INCOME_FROM_RECOVERY.getValue(), loanProductId, paymentTypeId,
        loanId, transactionId,
        transactionDate, amount, isReversal, paymentDetailId);
  }

  private void createJournalEntriesForCreditBalanceRefund(final LoanDTO loanDTO,
      final LoanTransactionDTO loanTransactionDTO,
      final Office office) {
    // loan properties
    final Long loanProductId = loanDTO.getLoanProductId();
    final Long loanId = loanDTO.getLoanId();
    final String currencyCode = loanDTO.getCurrencyCode();

    // transaction properties
    final String transactionId = loanTransactionDTO.getTransactionId();
    final LocalDate transactionDate = loanTransactionDTO.getTransactionDate();
    final BigDecimal refundAmount = loanTransactionDTO.getAmount();
    final boolean isReversal = loanTransactionDTO.isReversed();
    final Long paymentTypeId = loanTransactionDTO.getPaymentTypeId();
    final Long paymentDetailId = loanTransactionDTO.getPaymentDetailId();

    createAccrualBasedJournalEntriesAndReversalsForLoan(office, currencyCode,
        AccrualAccountsForLoan.LOAN_PORTFOLIO.getValue(),
        AccrualAccountsForLoan.OVERPAYMENT.getValue(), loanProductId,
        paymentTypeId, loanId, transactionId, transactionDate, refundAmount, isReversal,
        paymentDetailId);
  }

  private void createJournalEntriesForRefund(final LoanDTO loanDTO,
      final LoanTransactionDTO loanTransactionDTO, final Office office) {
    // loan properties
    final Long loanProductId = loanDTO.getLoanProductId();
    final Long loanId = loanDTO.getLoanId();
    final String currencyCode = loanDTO.getCurrencyCode();

    // transaction properties
    final String transactionId = loanTransactionDTO.getTransactionId();
    final LocalDate transactionDate = loanTransactionDTO.getTransactionDate();
    final BigDecimal refundAmount = loanTransactionDTO.getAmount();
    final boolean isReversal = loanTransactionDTO.isReversed();
    final Long paymentTypeId = loanTransactionDTO.getPaymentTypeId();
    final Long paymentDetailId = loanTransactionDTO.getPaymentDetailId();

    if (loanTransactionDTO.isAccountTransfer()) {
      createCashBasedJournalEntriesAndReversalsForLoan(office, currencyCode,
          CashAccountsForLoan.OVERPAYMENT.getValue(),
          FinancialActivityType.financialActivityTypeCodeMap.get(
              FinancialActivityType.LIABILITY_TRANSFER), loanProductId, paymentTypeId, loanId,
          transactionId, transactionDate,
          refundAmount, isReversal, paymentDetailId);
    } else {
      createCashBasedJournalEntriesAndReversalsForLoan(office, currencyCode,
          CashAccountsForLoan.OVERPAYMENT.getValue(),
          CashAccountsForLoan.FUND_SOURCE.getValue(), loanProductId, paymentTypeId, loanId,
          transactionId, transactionDate,
          refundAmount, isReversal, paymentDetailId);
    }
  }

  public void createCashBasedJournalEntriesAndReversalsForLoan(final Office office,
      final String currencyCode,
      final Integer accountTypeToBeDebited, final Integer accountTypeToBeCredited,
      final Long loanProductId, final Long paymentTypeId,
      final Long loanId, final String transactionId, final LocalDate transactionDate,
      final BigDecimal amount,
      final boolean isReversal, final Long paymentDetailId) {
    int accountTypeToDebitId = accountTypeToBeDebited;
    int accountTypeToCreditId = accountTypeToBeCredited;
    // reverse debits and credits for reversals
    if (isReversal) {
      accountTypeToDebitId = accountTypeToBeCredited;
      accountTypeToCreditId = accountTypeToBeDebited;
    }
    createJournalEntriesForLoan(office, currencyCode, accountTypeToDebitId, accountTypeToCreditId,
        loanProductId, paymentTypeId, loanId,
        transactionId, transactionDate, amount, paymentDetailId);
  }

  public void createDebitJournalEntryOrReversalForLoan(final Office office,
      final String currencyCode, final int accountMappingTypeId,
      final Long loanProductId, final Long paymentTypeId, final Long loanId,
      final String transactionId,
      final LocalDate transactionDate, final BigDecimal amount, final boolean isReversal,
      final Long paymentDetailId) {
    final GLAccount account = getLinkedGLAccountForLoanProduct(loanProductId, accountMappingTypeId,
        paymentTypeId);
    if (isReversal) {
      createCreditJournalEntryForLoan(office, currencyCode, account, loanId, transactionId,
          transactionDate, amount, paymentDetailId);
    } else {
      createDebitJournalEntryForLoan(office, currencyCode, account, loanId, transactionId,
          transactionDate, amount, paymentDetailId);
    }
  }

  private void createJournalEntriesForRefundForActiveLoan(LoanDTO loanDTO,
      LoanTransactionDTO loanTransactionDTO, Office office) {
    // loan properties
    final Long loanProductId = loanDTO.getLoanProductId();
    final Long loanId = loanDTO.getLoanId();
    final String currencyCode = loanDTO.getCurrencyCode();

    // transaction properties
    final String transactionId = loanTransactionDTO.getTransactionId();
    final LocalDate transactionDate = loanTransactionDTO.getTransactionDate();
    final BigDecimal principalAmount = loanTransactionDTO.getPrincipal();
    final BigDecimal interestAmount = loanTransactionDTO.getInterest();
    final BigDecimal feesAmount = loanTransactionDTO.getFees();
    final BigDecimal penaltiesAmount = loanTransactionDTO.getPenalties();
    final BigDecimal overPaymentAmount = loanTransactionDTO.getOverPayment();
    final boolean isReversal = loanTransactionDTO.isReversed();
    final Long paymentTypeId = loanTransactionDTO.getPaymentTypeId();
    final Long paymentDetailId = loanTransactionDTO.getPaymentDetailId();

    BigDecimal totalDebitAmount = new BigDecimal(0);

    if (principalAmount != null && principalAmount.compareTo(BigDecimal.ZERO) != 0) {
      totalDebitAmount = totalDebitAmount.add(principalAmount);
      createCreditJournalEntryOrReversalForLoan(office, currencyCode,
          CashAccountsForLoan.LOAN_PORTFOLIO, loanProductId,
          paymentTypeId, loanId, transactionId, transactionDate, principalAmount, !isReversal,
          paymentDetailId);
    }

    if (interestAmount != null && interestAmount.compareTo(BigDecimal.ZERO) != 0) {
      totalDebitAmount = totalDebitAmount.add(interestAmount);
      createCreditJournalEntryOrReversalForLoan(office, currencyCode,
          CashAccountsForLoan.INTEREST_ON_LOANS,
          loanProductId, paymentTypeId, loanId, transactionId, transactionDate, interestAmount,
          !isReversal, paymentDetailId);
    }

    if (feesAmount != null && feesAmount.compareTo(BigDecimal.ZERO) != 0) {
      totalDebitAmount = totalDebitAmount.add(feesAmount);

      List<ChargePaymentDTO> chargePaymentDTOs = new ArrayList<>();

      for (ChargePaymentDTO chargePaymentDTO : loanTransactionDTO.getFeePayments()) {
        chargePaymentDTOs.add(new ChargePaymentDTO(chargePaymentDTO.getChargeId(),
            chargePaymentDTO.getAmount().floatValue() < 0 ? chargePaymentDTO.getAmount()
                .multiply(new BigDecimal(-1))
                : chargePaymentDTO.getAmount(),
            chargePaymentDTO.getLoanChargeId()));
      }
      createCreditJournalEntryOrReversalForLoanCharges(office, currencyCode,
          CashAccountsForLoan.INCOME_FROM_FEES.getValue(), loanProductId, loanId, transactionId,
          transactionDate, feesAmount,
          !isReversal, chargePaymentDTOs, paymentDetailId);
    }

    if (penaltiesAmount != null && penaltiesAmount.compareTo(BigDecimal.ZERO) != 0) {
      totalDebitAmount = totalDebitAmount.add(penaltiesAmount);
      List<ChargePaymentDTO> chargePaymentDTOs = new ArrayList<>();

      for (ChargePaymentDTO chargePaymentDTO : loanTransactionDTO.getPenaltyPayments()) {
        chargePaymentDTOs.add(new ChargePaymentDTO(chargePaymentDTO.getChargeId(),
            chargePaymentDTO.getAmount().floatValue() < 0 ? chargePaymentDTO.getAmount()
                .multiply(new BigDecimal(-1))
                : chargePaymentDTO.getAmount(),
            chargePaymentDTO.getLoanChargeId()));
      }

      createCreditJournalEntryOrReversalForLoanCharges(office, currencyCode,
          CashAccountsForLoan.INCOME_FROM_PENALTIES.getValue(), loanProductId, loanId,
          transactionId, transactionDate,
          penaltiesAmount, !isReversal, chargePaymentDTOs, paymentDetailId);
    }

    if (overPaymentAmount != null && overPaymentAmount.compareTo(BigDecimal.ZERO) != 0) {
      totalDebitAmount = totalDebitAmount.add(overPaymentAmount);
      createCreditJournalEntryOrReversalForLoan(office, currencyCode,
          CashAccountsForLoan.OVERPAYMENT, loanProductId,
          paymentTypeId, loanId, transactionId, transactionDate, overPaymentAmount, !isReversal,
          paymentDetailId);
    }

    /*** create a single debit entry (or reversal) for the entire amount **/
    createDebitJournalEntryOrReversalForLoan(office, currencyCode,
        CashAccountsForLoan.FUND_SOURCE.getValue(),
        loanProductId, paymentTypeId, loanId, transactionId, transactionDate, totalDebitAmount,
        !isReversal, paymentDetailId);
  }

  public void createCreditJournalEntryOrReversalForLoan(final Office office,
      final String currencyCode, final Long loanId,
      final String transactionId, final LocalDate transactionDate, final BigDecimal amount,
      final boolean isReversal,
      final GLAccount account, final Long paymentDetailId) {
    if (isReversal) {
      createDebitJournalEntryForLoan(office, currencyCode, account, loanId, transactionId,
          transactionDate, amount, paymentDetailId);
    } else {
      createCreditJournalEntryForLoan(office, currencyCode, account, loanId, transactionId,
          transactionDate, amount, paymentDetailId);
    }
  }

  public void createCreditJournalEntryOrReversalForLoan(final Office office,
      final String currencyCode,
      final CashAccountsForLoan accountMappingType, final Long loanProductId,
      final Long paymentTypeId, final Long loanId,
      final String transactionId, final LocalDate transactionDate, final BigDecimal amount,
      final Boolean isReversal, final Long paymentDetailId) {
    final int accountMappingTypeId = accountMappingType.getValue();
    createCreditJournalEntryOrReversalForLoan(office, currencyCode, accountMappingTypeId,
        loanProductId, paymentTypeId, loanId,
        transactionId, transactionDate, amount, isReversal, paymentDetailId);
  }

  private void createCreditJournalEntryOrReversalForLoan(final Office office,
      final String currencyCode, final int accountMappingTypeId,
      final Long loanProductId, final Long paymentTypeId, final Long loanId,
      final String transactionId,
      final LocalDate transactionDate, final BigDecimal amount, final Boolean isReversal,
      final Long paymentDetailId) {
    final GLAccount account = getLinkedGLAccountForLoanProduct(loanProductId, accountMappingTypeId,
        paymentTypeId);
    createCreditJournalEntryOrReversalForLoan(office, currencyCode, loanId, transactionId,
        transactionDate, amount, isReversal,
        account, paymentDetailId);
  }

  public void createAccrualBasedJournalEntriesAndReversalsForLoan(final Office office,
      final String currencyCode,
      final Integer accountTypeToBeDebited, final Integer accountTypeToBeCredited,
      final Long loanProductId, final Long paymentTypeId,
      final Long loanId, final String transactionId, final LocalDate transactionDate,
      final BigDecimal amount,
      final boolean isReversal, final Long paymentDetailId) {
    int accountTypeToDebitId = accountTypeToBeDebited;
    int accountTypeToCreditId = accountTypeToBeCredited;
    // reverse debits and credits for reversals
    if (isReversal) {
      accountTypeToDebitId = accountTypeToBeCredited;
      accountTypeToCreditId = accountTypeToBeDebited;
    }
    createJournalEntriesForLoan(office, currencyCode, accountTypeToDebitId, accountTypeToCreditId,
        loanProductId, paymentTypeId, loanId,
        transactionId, transactionDate, amount, paymentDetailId);
  }

  public void createAccrualBasedJournalEntriesAndReversalsForLoanCharges(final Office office,
      final String currencyCode,
      final Integer accountTypeToBeDebited, final Integer accountTypeToBeCredited,
      final Long loanProductId, final Long loanId,
      final String transactionId, final LocalDate transactionDate, final BigDecimal totalAmount,
      final boolean isReversal,
      final List<ChargePaymentDTO> chargePaymentDTOs, final Long paymentDetailId) {

    GLAccount receivableAccount = getLinkedGLAccountForLoanCharges(loanProductId,
        accountTypeToBeDebited, null);
    final Map<GLAccount, BigDecimal> creditDetailsMap = new LinkedHashMap<>();
    for (final ChargePaymentDTO chargePaymentDTO : chargePaymentDTOs) {
      final Long chargeId = chargePaymentDTO.getChargeId();
      final GLAccount chargeSpecificAccount = getLinkedGLAccountForLoanCharges(loanProductId,
          accountTypeToBeCredited, chargeId);
      BigDecimal chargeSpecificAmount = chargePaymentDTO.getAmount();

      // adjust net credit amount if the account is already present in the
      // map
      if (creditDetailsMap.containsKey(chargeSpecificAccount)) {
        final BigDecimal existingAmount = creditDetailsMap.get(chargeSpecificAccount);
        chargeSpecificAmount = chargeSpecificAmount.add(existingAmount);
      }
      creditDetailsMap.put(chargeSpecificAccount, chargeSpecificAmount);
    }

    BigDecimal totalCreditedAmount = BigDecimal.ZERO;
    for (final Map.Entry<GLAccount, BigDecimal> entry : creditDetailsMap.entrySet()) {
      final GLAccount account = entry.getKey();
      final BigDecimal amount = entry.getValue();
      totalCreditedAmount = totalCreditedAmount.add(amount);
      if (isReversal) {
        createDebitJournalEntryForLoan(office, currencyCode, account, loanId, transactionId,
            transactionDate, amount, paymentDetailId);
        createCreditJournalEntryForLoan(office, currencyCode, receivableAccount, loanId,
            transactionId, transactionDate, amount, paymentDetailId);
      } else {
        createDebitJournalEntryForLoan(office, currencyCode, receivableAccount, loanId,
            transactionId, transactionDate, amount, paymentDetailId);
        createCreditJournalEntryForLoan(office, currencyCode, account, loanId, transactionId,
            transactionDate, amount, paymentDetailId);
      }
    }

    Assert.isTrue(totalAmount.compareTo(totalCreditedAmount) == 0,
        "Meltdown in advanced accounting...sum of all charges is not equal to the fee charge for a transaction");
  }

  public void createCreditJournalEntryOrReversalForLoanCharges(final Office office,
      final String currencyCode,
      final int accountMappingTypeId, final Long loanProductId, final Long loanId,
      final String transactionId,
      final LocalDate transactionDate, final BigDecimal totalAmount, final boolean isReversal,
      final List<ChargePaymentDTO> chargePaymentDTOs, final Long paymentDetailId) {
    /***
     * Map to track each account and the net credit to be made for a particular account
     ***/
    final Map<GLAccount, BigDecimal> creditDetailsMap = new LinkedHashMap<>();
    for (final ChargePaymentDTO chargePaymentDTO : chargePaymentDTOs) {
      final Long chargeId = chargePaymentDTO.getChargeId();
      final GLAccount chargeSpecificAccount = getLinkedGLAccountForLoanCharges(loanProductId,
          accountMappingTypeId, chargeId);
      BigDecimal chargeSpecificAmount = chargePaymentDTO.getAmount();

      // adjust net credit amount if the account is already present in the
      // map
      if (creditDetailsMap.containsKey(chargeSpecificAccount)) {
        final BigDecimal existingAmount = creditDetailsMap.get(chargeSpecificAccount);
        chargeSpecificAmount = chargeSpecificAmount.add(existingAmount);
      }
      creditDetailsMap.put(chargeSpecificAccount, chargeSpecificAmount);
    }

    BigDecimal totalCreditedAmount = BigDecimal.ZERO;
    for (final Map.Entry<GLAccount, BigDecimal> entry : creditDetailsMap.entrySet()) {
      final GLAccount account = entry.getKey();
      final BigDecimal amount = entry.getValue();
      totalCreditedAmount = totalCreditedAmount.add(amount);
      if (isReversal) {
        createDebitJournalEntryForLoan(office, currencyCode, account, loanId, transactionId,
            transactionDate, amount, paymentDetailId);
      } else {
        createCreditJournalEntryForLoan(office, currencyCode, account, loanId, transactionId,
            transactionDate, amount, paymentDetailId);
      }
    }

    Assert.isTrue(totalAmount.compareTo(totalCreditedAmount) == 0,
        "Meltdown in advanced accounting...sum of all charges is not equal to the fee charge for a transaction");
  }

  private void createJournalEntriesForLoan(final Office office, final String currencyCode,
      final int accountTypeToDebitId,
      final int accountTypeToCreditId, final Long loanProductId, final Long paymentTypeId,
      final Long loanId,
      final String transactionId, final LocalDate transactionDate, final BigDecimal amount,
      final Long paymentDetailId) {
    final GLAccount debitAccount = getLinkedGLAccountForLoanProduct(loanProductId,
        accountTypeToDebitId, paymentTypeId);
    final GLAccount creditAccount = getLinkedGLAccountForLoanProduct(loanProductId,
        accountTypeToCreditId, paymentTypeId);
    createDebitJournalEntryForLoan(office, currencyCode, debitAccount, loanId, transactionId,
        transactionDate, amount, paymentDetailId);
    createCreditJournalEntryForLoan(office, currencyCode, creditAccount, loanId, transactionId,
        transactionDate, amount, paymentDetailId);
  }

  public GLAccount getLinkedGLAccountForLoanProduct(final Long loanProductId,
      final int accountMappingTypeId, final Long paymentTypeId) {
    GLAccount glAccount = null;
    if (isOrganizationAccount(accountMappingTypeId)) {
      FinancialActivityAccount financialActivityAccount = this.financialActivityAccountRepository
          .findFirstByFinancialActivityType(
              FinancialActivityType.intToEnumMap.get(accountMappingTypeId));
      glAccount = financialActivityAccount.getGlAccount();
    } else {
      ProductToGLAccountMapping accountMapping = productToGLAccountMappingRepository.findCoreProductToFinAccountMapping(
          loanProductId,
          PortfolioProductType.LOAN.name(), accountMappingTypeId);

      /****
       * Get more specific mapping for FUND source accounts (based on payment channels). Note that fund source
       * placeholder ID would be same for both cash and accrual accounts
       ***/
      if (accountMappingTypeId == CashAccountsForLoan.FUND_SOURCE.getValue()) {
        final ProductToGLAccountMapping paymentChannelSpecificAccountMapping = productToGLAccountMappingRepository
            .findByProductIdAndProductTypeAndFinancialAccountTypeAndPaymentType(loanProductId,
                PortfolioProductType.LOAN.name(), accountMappingTypeId, paymentTypeId);
        if (paymentChannelSpecificAccountMapping != null) {
          accountMapping = paymentChannelSpecificAccountMapping;
        }
      }

      Assert.isTrue(accountMapping != null,
          "No mapping exists for loan product " + loanProductId + " and account mapping type "
              + AccrualAccountsForLoan.fromInt(accountMappingTypeId).toString());

      glAccount = accountMapping.getGlAccount();
    }
    return glAccount;
  }

  private GLAccount getLinkedGLAccountForLoanCharges(final Long loanProductId,
      final int accountMappingTypeId, final Long chargeId) {
    ProductToGLAccountMapping accountMapping = productToGLAccountMappingRepository.findCoreProductToFinAccountMapping(
        loanProductId,
        PortfolioProductType.LOAN.name(), accountMappingTypeId);
    /*****
     * Get more specific mappings for Charges and penalties (based on the actual charge /penalty coupled with the
     * loan product). Note the income from fees and income from penalties placeholder ID would be the same for both
     * cash and accrual based accounts
     *****/

    if (accountMappingTypeId == CashAccountsForLoan.INCOME_FROM_FEES.getValue()
        || accountMappingTypeId == CashAccountsForLoan.INCOME_FROM_PENALTIES.getValue()) {
      final ProductToGLAccountMapping chargeSpecificIncomeAccountMapping = productToGLAccountMappingRepository
          .findProductIdAndProductTypeAndFinancialAccountTypeAndChargeId(loanProductId,
              PortfolioProductType.LOAN.name(),
              accountMappingTypeId, chargeId);
      if (chargeSpecificIncomeAccountMapping != null) {
        accountMapping = chargeSpecificIncomeAccountMapping;
      }
    }
    return accountMapping.getGlAccount();
  }

  private boolean isOrganizationAccount(final int accountMappingTypeId) {
    boolean isOrganizationAccount = false;
    if (FinancialActivityType.intToEnumMap.get(accountMappingTypeId) != null) {
      isOrganizationAccount = true;
    }
    return isOrganizationAccount;
  }

  private void createDebitJournalEntryForLoan(final Office office, final String currencyCode,
      final GLAccount account, final Long loanId,
      final String transactionId, final LocalDate transactionDate, final BigDecimal amount,
      final Long paymentDetailId) {
    final boolean manualEntry = false;
    LoanTransaction loanTransaction = null;
    String modifiedTransactionId = transactionId;
    if (StringUtils.isNumeric(transactionId)) {
      long id = Long.parseLong(transactionId);
      loanTransaction = transactionRepository.find(id)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN_TRANSACTION, id));
      modifiedTransactionId = LOAN_TRANSACTION_IDENTIFIER + transactionId;
    }
    String receiptNumber = null;
    PaymentDetail paymentDetail = null;
    if (paymentDetailId != null) {
      paymentDetail = paymentDetailRepository.find(paymentDetailId).orElse(null);
      if (paymentDetail != null) {
        receiptNumber = paymentDetail.getReceiptNumber();
      }
    }
    final JournalEntry journalEntry = JournalEntry.createNew(office, paymentDetail, account,
        currencyCode,
        modifiedTransactionId,
        manualEntry, transactionDate, JournalEntryType.DEBIT, amount, null,
        PortfolioProductType.LOAN, loanId, receiptNumber,
        loanTransaction, null, null, null);
    journalEntryRepository.save(journalEntry);
  }

  private void createCreditJournalEntryForLoan(final Office office, final String currencyCode,
      final GLAccount account, final Long loanId,
      final String transactionId, final LocalDate transactionDate, final BigDecimal amount,
      final Long paymentDetailId) {
    final boolean manualEntry = false;
    LoanTransaction loanTransaction = null;
    String modifiedTransactionId = transactionId;
    if (StringUtils.isNumeric(transactionId)) {
      long id = Long.parseLong(transactionId);
      loanTransaction = transactionRepository.find(id)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN_TRANSACTION, id));
      modifiedTransactionId = LOAN_TRANSACTION_IDENTIFIER + transactionId;
    }
    String receiptNumber = null;
    PaymentDetail paymentDetail = null;
    if (paymentDetailId != null) {
      paymentDetail = paymentDetailRepository.find(paymentDetailId).orElse(null);
      if (paymentDetail != null) {
        receiptNumber = paymentDetail.getReceiptNumber();
      }
    }
    final JournalEntry journalEntry = JournalEntry.createNew(office, paymentDetail, account,
        currencyCode,
        modifiedTransactionId,
        manualEntry, transactionDate, JournalEntryType.CREDIT, amount, null,
        PortfolioProductType.LOAN, loanId, receiptNumber,
        loanTransaction, null, null, null);
    journalEntryRepository.save(journalEntry);
  }
}
