package com.lipalater.loan.dto.system.code;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PutCodeRequest")
public class PutCodeRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 6017262036773183183L;

  @NotBlank
  private String name;
}
