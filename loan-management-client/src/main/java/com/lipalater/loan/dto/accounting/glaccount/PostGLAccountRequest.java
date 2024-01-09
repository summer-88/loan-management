package com.lipalater.loan.dto.accounting.glaccount;

import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostGLAccountRequest")
public class PostGLAccountRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 4399663072703137265L;

  private Long parentId;

  @NotBlank
  private String name;

  @NotBlank
  private String glCode;

  @NotNull
  private Boolean disabled;

  @NotNull
  private Boolean manualEntriesAllowed;

  private Long tagId;

  @NotNull
  private GLAccountType type;

  @NotNull
  private GLAccountUsage usage;

  private String description;

  @NotNull
  private Boolean reconciliationEnabled;

  private String externalId;
}
