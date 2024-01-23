package com.lipalater.loan.dto.tax.data;

import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.glaccount.data.GLAccountData;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TaxComponentData implements Serializable {

  @Serial
  private static final long serialVersionUID = -2377938214918475210L;

  private final Long id;

  private final String name;

  private final BigDecimal percentage;

  private final GLAccountType debitAccountType;

  private final GLAccountData debitAccount;

  private final GLAccountType creditAccountType;

  private final GLAccountData creditAccount;

  private final LocalDate startDate;

  private final Collection<TaxComponentHistoryData> taxComponentHistories;

}
