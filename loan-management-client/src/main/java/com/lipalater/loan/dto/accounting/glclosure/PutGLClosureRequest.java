package com.lipalater.loan.dto.accounting.glclosure;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PutGLClosureRequest")
public class PutGLClosureRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 1051596555648041833L;

  private String comments;
}
