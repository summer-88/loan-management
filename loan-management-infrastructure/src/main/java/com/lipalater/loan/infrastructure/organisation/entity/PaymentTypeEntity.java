package com.lipalater.loan.infrastructure.organisation.entity;

import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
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
@Table(name = "org_payment_type")
public class PaymentTypeEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -5504737543974514281L;

  @Size(max = 255)
  @NotBlank
  @Column(name = "name", nullable = false)
  private String name;

  @Size(max = 1024)
  @Column(name = "description", length = 1024)
  private String description;

  @NotNull
  @Column(name = "is_cash_payment", nullable = false)
  private Boolean isCashPayment;

  @NotNull
  @Column(name = "position", nullable = false)
  private Integer position;
}