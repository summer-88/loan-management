package com.lipalater.loan.infrastracture.loan.entity;

import com.lipalater.loan.dto.loan.product.enums.RateAppliesTo;
import com.lipalater.loan.infrastracture.common.entity.AuditableEntity;
import com.lipalater.loan.infrastracture.organisation.entity.UserEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_rate", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"name"}, name = "name")})
public class RateEntity extends AuditableEntity {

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

  @ManyToOne
  @JoinColumn(name = "approve_user", nullable = true)
  private UserEntity approveUser;

}
