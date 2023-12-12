package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.loan.enums.GroupType;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class ProductGroup extends AuditableModel implements Entity<ProductGroup, Long> {

  @Serial
  private static final long serialVersionUID = 6425715611240065685L;

  private GroupType type;

  private String name;

  private Integer hierarchy;

  private Long parentId;

  private String parentName;

  private List<ProductGroup> children;

  @Override
  public Long id() {
    return getId();
  }
}
