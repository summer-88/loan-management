package com.lipalater.loan.domain.accounting.service;

import com.lipalater.loan.domain.accounting.repository.AccountTransferTransactionRepository;
import com.lipalater.loan.domain.loan.account.data.LoanTransactionEnumData;
import com.lipalater.loan.dto.loan.account.ChargePaymentDTO;
import com.lipalater.loan.dto.loan.account.LoanDTO;
import com.lipalater.loan.dto.loan.account.LoanTransactionDTO;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class JournalEntryWritePlatformServiceJpaRepositoryImpl implements JournalEntryWritePlatformService {

    private final AccountTransferTransactionRepository accountTransferTransactionRepository;

    @Resource
    Map<String, AccountingProcessorForLoan> accountingProcessorForLoanMap;

    @Override
    @Transactional
    public void createJournalEntriesForLoan(Map<String, Object> accountingBridgeData) {
        final boolean cashBasedAccountingEnabled = (Boolean) accountingBridgeData.get(
            "cashBasedAccountingEnabled");
        final boolean upfrontAccrualBasedAccountingEnabled = (Boolean) accountingBridgeData.get(
            "upfrontAccrualBasedAccountingEnabled");
        final boolean periodicAccrualBasedAccountingEnabled = (Boolean) accountingBridgeData.get(
            "periodicAccrualBasedAccountingEnabled");

        if (cashBasedAccountingEnabled || upfrontAccrualBasedAccountingEnabled
            || periodicAccrualBasedAccountingEnabled) {
            final LoanDTO loanDTO = populateLoanDtoFromMap(accountingBridgeData,
                cashBasedAccountingEnabled,
                upfrontAccrualBasedAccountingEnabled, periodicAccrualBasedAccountingEnabled);

            AccountingProcessorForLoan accountingProcessorForLoan = accountingProcessorForLoanMap.get(
                loanDTO.isCashBasedAccountingEnabled() ? "cashBasedAccountingProcessorForLoan"
                    : "accrualBasedAccountingProcessorForLoan");
            accountingProcessorForLoan.createJournalEntriesForLoan(loanDTO);
        }
    }

    public LoanDTO populateLoanDtoFromMap(final Map<String, Object> accountingBridgeData,
        final boolean cashBasedAccountingEnabled,
        final boolean upfrontAccrualBasedAccountingEnabled,
        final boolean periodicAccrualBasedAccountingEnabled) {
        final Long loanId = (Long) accountingBridgeData.get("loanId");
        final Long loanProductId = (Long) accountingBridgeData.get("loanProductId");
        final Long officeId = (Long) accountingBridgeData.get("officeId");
        final CurrencyDto currencyData = (CurrencyDto) accountingBridgeData.get("currency");
        final List<LoanTransactionDTO> newLoanTransactions = new ArrayList<>();
        boolean isAccountTransfer = (Boolean) accountingBridgeData.get("isAccountTransfer");

        @SuppressWarnings("unchecked") final List<Map<String, Object>> newTransactionsMap = (List<Map<String, Object>>) accountingBridgeData.get(
            "newLoanTransactions");

        for (final Map<String, Object> map : newTransactionsMap) {
            final Long transactionOfficeId = (Long) map.get("officeId");
            final String transactionId = ((Long) map.get("id")).toString();
            final LocalDate transactionDate = ((LocalDate) map.get("date"));
            final LoanTransactionEnumData transactionType = (LoanTransactionEnumData) map.get("type");
            final BigDecimal amount = (BigDecimal) map.get("amount");
            final BigDecimal principal = (BigDecimal) map.get("principalPortion");
            final BigDecimal interest = (BigDecimal) map.get("interestPortion");
            final BigDecimal fees = (BigDecimal) map.get("feeChargesPortion");
            final BigDecimal penalties = (BigDecimal) map.get("penaltyChargesPortion");
            final BigDecimal overPayments = (BigDecimal) map.get("overPaymentPortion");
            final boolean reversed = (Boolean) map.get("reversed");
            final Long paymentTypeId = (Long) map.get("paymentTypeId");

            final List<ChargePaymentDTO> feePaymentDetails = new ArrayList<>();
            final List<ChargePaymentDTO> penaltyPaymentDetails = new ArrayList<>();
            // extract charge payment details (if exists)
            if (map.containsKey("loanChargesPaid")) {
                @SuppressWarnings("unchecked") final List<Map<String, Object>> loanChargesPaidData = (List<Map<String, Object>>) map.get(
                    "loanChargesPaid");
                for (final Map<String, Object> loanChargePaid : loanChargesPaidData) {
                    final Long chargeId = (Long) loanChargePaid.get("chargeId");
                    final Long loanChargeId = (Long) loanChargePaid.get("loanChargeId");
                    final boolean isPenalty = (Boolean) loanChargePaid.get("isPenalty");
                    final BigDecimal chargeAmountPaid = (BigDecimal) loanChargePaid.get("amount");
                    final ChargePaymentDTO chargePaymentDTO = new ChargePaymentDTO(chargeId, chargeAmountPaid,
                        loanChargeId);
                    if (isPenalty) {
                        penaltyPaymentDetails.add(chargePaymentDTO);
                    } else {
                        feePaymentDetails.add(chargePaymentDTO);
                    }
                }
            }

            if (!isAccountTransfer) {
                isAccountTransfer = accountTransferTransactionRepository.existsBySavingsTransactionId(
                    Long.parseLong(transactionId));
            }
            final LoanTransactionDTO transaction = new LoanTransactionDTO(transactionOfficeId,
                paymentTypeId, transactionId,
                transactionDate,
                new com.lipalater.loan.dto.loan.enums.LoanTransactionEnumData(transactionType.id(),
                    transactionType.getCode(), transactionType.getValue()), amount, principal, interest,
                fees, penalties, overPayments, reversed,
                penaltyPaymentDetails, feePaymentDetails, isAccountTransfer);
            Boolean isLoanToLoanTransfer = (Boolean) accountingBridgeData.get("isLoanToLoanTransfer");
            if (isLoanToLoanTransfer != null && isLoanToLoanTransfer) {
                transaction.setLoanToLoanTransfer(true);
            } else {
                transaction.setLoanToLoanTransfer(false);
            }
            newLoanTransactions.add(transaction);
        }

        return new LoanDTO(loanId, loanProductId, officeId, currencyData.getCode(),
            cashBasedAccountingEnabled,
            upfrontAccrualBasedAccountingEnabled, periodicAccrualBasedAccountingEnabled,
            newLoanTransactions);
    }
}
