package com.lipalater.loan.dto.organization.currency;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
@Schema(description = "CurrencyDto")
public class CurrencyDto implements Serializable {

  @Serial
  private static final long serialVersionUID = 1888358782434545909L;

  @Schema(example = "USD")
  public String code;
  @Schema(example = "US Dollar")
  public String name;
  @Schema(example = "2")
  public Integer decimalPlaces;
  @Schema(example = "100")
  public Integer inMultiplesOf;
  @Schema(example = "$")
  public String displaySymbol;
  @Schema(example = "currency.USD")
  public String nameCode;
  @Schema(example = "US Dollar ($)")
  public String displayLabel;
}
