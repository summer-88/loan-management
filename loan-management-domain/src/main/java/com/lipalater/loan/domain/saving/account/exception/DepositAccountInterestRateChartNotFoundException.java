package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

public class DepositAccountInterestRateChartNotFoundException extends BaseException {

    public DepositAccountInterestRateChartNotFoundException(final Long id) {
        super("error.msg.deposit.account.interest.rate.chart.id.invalid",
                "Deposit Account Interest rate chart with identifier " + id + " does not exist");
    }

    public DepositAccountInterestRateChartNotFoundException(Long id, EmptyResultDataAccessException e) {
        super("error.msg.deposit.account.interest.rate.chart.id.invalid",
                "Deposit Account Interest rate chart with identifier " + id + " does not exist", e);
    }
}
