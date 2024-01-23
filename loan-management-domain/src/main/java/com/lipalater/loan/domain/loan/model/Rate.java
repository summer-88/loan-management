package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.product.loan.enums.RateAppliesTo;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Setter
@Getter
@ToString(callSuper = true)
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_rate", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"name"}, name = "name")})
public class Rate extends AuditableEntity<Rate> {

  @Serial
  private static final long serialVersionUID = -8257338397489500665L;
  @Column(name = "name", length = 250, unique = true)
  private String name;
  @Column(name = "percentage", scale = 10, precision = 2, nullable = false)
  private BigDecimal percentage;
  @Enumerated(EnumType.STRING)
  @Column(name = "product_apply", length = 16)
  private RateAppliesTo productApply;
  @Column(name = "active", nullable = false)
  private Boolean active;
  @Column(name = "approve_user", nullable = true)
  private Long approveUser;

  public static Rate create(String name, BigDecimal percentage, RateAppliesTo productApply,
      Long approveUser) {
    Rate rate = new Rate();
    rate.setName(name);
    rate.setPercentage(percentage);
    rate.setProductApply(productApply);
    rate.setActive(true);
    rate.setApproveUser(approveUser);
    return rate;
  }

  public void update(String name, BigDecimal percentage, RateAppliesTo productApply, Boolean active,
      Long approveUser) {
    this.setName(name);
    this.setPercentage(percentage);
    this.setProductApply(productApply);
    this.setActive(active);
    this.setApproveUser(approveUser);
  }
}
