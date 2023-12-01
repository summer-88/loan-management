package com.lipalater.loan.dto.loan.group;

import com.lipalater.loan.dto.shared.DTO;
import java.util.List;
import lombok.Data;

@Data
public class ProductGroupDTO extends DTO {

  private Integer id;

  private String type;

  private String name;

  private Integer hierarchy;

  private Integer parentId;

  private String parentName;

  private List<ProductGroupDTO> children;
}
