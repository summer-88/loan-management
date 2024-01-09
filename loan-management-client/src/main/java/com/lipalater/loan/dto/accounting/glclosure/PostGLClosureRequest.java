package com.lipalater.loan.dto.accounting.glclosure;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostGLClosureRequest")
public class PostGLClosureRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 6330371963470842348L;

  @NotNull
  private Long officeId;

  @NotBlank
  private String closingDate;

  private String comments;
}
