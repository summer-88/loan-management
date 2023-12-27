package com.lipalater.loan.dto.organization.currency;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "PutCurrenciesRequest")
public class PutCurrenciesRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -4506933771658236444L;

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
