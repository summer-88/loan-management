package com.lipalater.loan.dto.organization.currency;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.util.Collection;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "GetCurrenciesResponse")
public class GetCurrenciesResponse implements Serializable {

  @Serial
  private static final long serialVersionUID = 6790981289836366886L;

  private Collection<CurrencyDto> selectedCurrencyOptions;

  private Collection<CurrencyDto> currencyOptions;
}
