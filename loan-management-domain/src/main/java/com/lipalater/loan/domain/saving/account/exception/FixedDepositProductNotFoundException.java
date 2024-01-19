package com.lipalater.loan.domain.saving.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import org.springframework.dao.EmptyResultDataAccessException;

public class FixedDepositProductNotFoundException extends BaseException {

  public FixedDepositProductNotFoundException(final Long id) {
    super("error.msg.fixeddepositproduct.id.invalid",
        "Fixed deposit product with identifier " + id + " does not exist");
  }

  public FixedDepositProductNotFoundException(Long id, EmptyResultDataAccessException e) {
    super("error.msg.fixeddepositproduct.id.invalid",
        "Fixed deposit product with identifier " + id + " does not exist", e);
  }
}
