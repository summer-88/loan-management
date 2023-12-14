package com.lipalater.loan.dto.accounting.gl;

import com.lipalater.loan.dto.shared.DTO;
import lombok.Data;

@Data
public class GLAccountDTO extends DTO {

  private Long id;

  private Long parentId;

  private String parentName;

  private String parentCode;

  private String name;

  private String nameDecorated;

  private String glCode;

  private Boolean disabled;

  private Boolean manualEntriesAllowed;

  private Long tagId;

  private String type;

  private String usage;

  private String description;

  private String externalId;

  private Boolean reconciliationEnabled;
}
