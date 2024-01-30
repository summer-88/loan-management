package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.loan.enums.GroupType;
import com.lipalater.loan.dto.product.group.data.ProductGroupData;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "product_group")
public class ProductGroup extends AuditableEntity<ProductGroup> {

  @Serial
  private static final long serialVersionUID = 6425715611240065685L;

  @NotNull
  @Enumerated(EnumType.STRING)
  @Column(name = "type", nullable = false, length = 64)
  private GroupType type;
  @Size(max = 255)
  @NotNull
  @Column(name = "name", nullable = false)
  private String name;
  @NotNull
  @Column(name = "hierarchy", nullable = false)
  private Integer hierarchy;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id")
  private ProductGroup parent;

  @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
  @JoinColumn(name = "parent_id")
  private List<ProductGroup> children;

  public ProductGroupData toData() {
    return new ProductGroupData(getId(), getType(), getName(), getHierarchy());
  }

}
