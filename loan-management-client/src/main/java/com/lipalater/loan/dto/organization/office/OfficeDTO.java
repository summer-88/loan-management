package com.lipalater.loan.dto.organization.office;

import com.lipalater.loan.dto.shared.DTO;
import lombok.Data;

@Data
public class OfficeDTO extends DTO {

  private Integer id;

  private String name;

  private String nameDecorated;

  private String openingDate;

  private Integer hierarchy;

  private Integer parentId;

  private String parentName;
}
