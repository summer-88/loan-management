package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import java.io.Serial;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class Currency extends BaseModel implements Entity<Currency, Long> {

  @Serial
  private static final long serialVersionUID = 5602395298657265524L;

  private String code;

  private String name;

  private Integer decimalPlaces;

  private String displaySymbol;

  private Integer inMultiplesOf;

  private String nameCode;

  private String displayLabel;

  public CurrencyDto toData() {
    return new CurrencyDto(this.code, this.name, this.decimalPlaces, this.inMultiplesOf,
        this.displaySymbol, this.nameCode, this.displayLabel);
  }

  public CurrencyDto toData(final int digitsAfterDecimalSupported, final Integer inMultiplesOf) {
    return new CurrencyDto(this.code, this.name, digitsAfterDecimalSupported, inMultiplesOf,
        this.displaySymbol, this.nameCode, this.displayLabel);
  }

  @Override
  public Long id() {
    return getId();
  }
}
