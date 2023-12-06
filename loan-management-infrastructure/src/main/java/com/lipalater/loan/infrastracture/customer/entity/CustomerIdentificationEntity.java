package com.lipalater.loan.infrastracture.customer.entity;

import com.lipalater.loan.domain.customer.enums.IdentifierType;
import com.lipalater.loan.infrastracture.common.entity.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Table(name = "customer_identification")
public class CustomerIdentificationEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -3736570683748322321L;

  @ManyToOne
  @JoinColumn(name = "customer_id")
  private CustomerEntity customer;

  @NotNull
  @Column(name = "identifier_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private IdentifierType identifierType;

  @NotBlank
  @Column(name = "document_key", length = 64, nullable = false)
  private String documentKey;

  @Column(name = "description", length = 512)
  private String description;
}
