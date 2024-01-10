package com.lipalater.loan.dto.system.codevalue;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostCodeValueRequest")
public class PostCodeValueRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 6787326702743967804L;

  @NotNull
  private Long codeId;

  @NotBlank
  private String name;

  private String description;

  private Integer position;

  private Boolean isActive;

  private Boolean isDefault;
}
