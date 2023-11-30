package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.loan.enums.GroupType;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import lombok.Data;

@Data
public class ProductGroup extends BaseModel implements Entity<ProductGroup, Integer>, Serializable {

  @Serial
  private static final long serialVersionUID = 6425715611240065685L;

  private Integer id;

  private GroupType type;

  private String name;

  private Integer hierarchy;

  private Integer parentId;

  private String parentName;

  private List<ProductGroup> children;

  @Override
  public Integer id() {
    return id;
  }
}
