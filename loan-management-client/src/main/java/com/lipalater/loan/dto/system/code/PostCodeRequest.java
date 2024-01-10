package com.lipalater.loan.dto.system.code;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostCodeRequest")
public class PostCodeRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 4399663072703137265L;

  @NotBlank
  private String name;
}
