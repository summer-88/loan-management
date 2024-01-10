package com.lipalater.loan.dto.loan.group;

import com.lipalater.loan.dto.loan.enums.GroupType;
import com.lipalater.loan.dto.shared.DTO;
import java.util.List;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductGroupDTO extends DTO {

  private Long id;

  private GroupType type;

  private String name;

  private Integer hierarchy;

  private Long parentId;

  private String parentName;

  private List<ProductGroupDTO> children;
}
