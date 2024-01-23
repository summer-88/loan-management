package com.lipalater.loan.dto.product.group;

import com.lipalater.loan.dto.loan.enums.GroupType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PutProductGroupRequest")
public class PutProductGroupRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -393169137310827142L;

  @NotNull
  private GroupType type;

  @NotBlank
  private String name;

  private Integer parentId;
}
