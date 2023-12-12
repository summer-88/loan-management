package com.lipalater.loan.dto.organization.currency;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "PutCurrenciesRequest")
public class PutCurrenciesRequest {

  @Schema(example = """
      ["KES",
      "BND",
      "LBP",
      "GHC",
      "USD",
      "XOF",
      "AED",
      "AMD"]""")
  private String[] currencies;
}
