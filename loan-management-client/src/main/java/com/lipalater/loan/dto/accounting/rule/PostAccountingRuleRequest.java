package com.lipalater.loan.dto.accounting.rule;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostAccountingRuleRequest")
public class PostAccountingRuleRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 184128277857293628L;

  private Long officeId;

  @NotBlank
  private String name;

  private Long accountToDebit;

  private String debitTags;

  private Long accountToCredit;

  private String creditTags;

  private String description;

  private Boolean allowMultipleCredits;

  private Boolean allowMultipleDebits;
}
