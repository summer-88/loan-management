package com.lipalater.loan.app.accounting.executor;

import com.lipalater.loan.app.authentication.CustomUser;
import com.lipalater.loan.app.authentication.SecurityUtils;
import org.springframework.stereotype.Component;

@Component
public class JournalCommonExecutor {

  public String generateTransactionId(Long officeId) {
    final CustomUser user = SecurityUtils.getCurrentUser();
    final Long time = System.currentTimeMillis();
    final String uniqueVal = String.valueOf(time) + user.getId() + officeId;
    return Long.toHexString(Long.parseLong(uniqueVal));
  }
}
