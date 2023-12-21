package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MonetaryCurrency implements Serializable {

  @Serial
  private static final long serialVersionUID = 493306553211850812L;


  private String code;

  private int digitsAfterDecimal;

  private Integer inMultiplesOf;

  public MonetaryCurrency(final String code, final int digitsAfterDecimal,
      final Integer inMultiplesOf) {
    this.code = code;
    this.digitsAfterDecimal = digitsAfterDecimal;
    this.inMultiplesOf = inMultiplesOf;
  }

  public static MonetaryCurrency fromApplicationCurrency(Currency currency) {
    return new MonetaryCurrency(currency.getCode(), currency.getDecimalPlaces(),
        currency.getInMultiplesOf());
  }

  public static MonetaryCurrency fromCurrencyData(final CurrencyDto currencyDto) {
    return new MonetaryCurrency(currencyDto.getCode(), currencyDto.getDecimalPlaces(),
        currencyDto.getInMultiplesOf());
  }

  public MonetaryCurrency copy() {
    return new MonetaryCurrency(this.code, this.digitsAfterDecimal, this.inMultiplesOf);
  }

}
