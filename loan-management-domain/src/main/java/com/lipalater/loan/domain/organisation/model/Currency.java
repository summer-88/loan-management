package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "org_currency")
public class Currency extends BaseEntity<Currency> {

  @Serial
  private static final long serialVersionUID = 5602395298657265524L;

  @Size(max = 8)
  @NotBlank
  @Column(name = "code", nullable = false, length = 8)
  private String code;

  @Size(max = 32)
  @NotBlank
  @Column(name = "name", nullable = false, length = 32)
  private String name;

  @NotNull
  @Column(name = "decimal_places", nullable = false)
  private int decimalPlaces;

  @Column(name = "currency_multiples_of")
  private Integer inMultiplesOf;

  @Size(max = 16)
  @Column(name = "display_symbol", length = 16)
  private String displaySymbol;

  @Size(max = 64)
  @NotBlank
  @Column(name = "name_code", nullable = false, length = 64)
  private String nameCode;

  @Size(max = 128)
  @NotBlank
  @Column(name = "display_label", nullable = false, length = 128)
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
