package com.lipalater.loan.dto.loan.product;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "GetLoanProductPageResponse")
public class GetLoanProductPageResponse implements Serializable {

  @Serial
  private static final long serialVersionUID = 530313438611030516L;

  private Long id;

  private String name;

  private String shortName;

  private String description;

  private String productGroup;
}
