package com.lipalater.loan.infrastracture.customer.entity;

import com.lipalater.loan.domain.customer.enums.IdentifierType;
import com.lipalater.loan.infrastracture.common.entity.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
@Table(name = "customer_blacklist")
public class CustomerBlacklistEntity extends AuditableEntity {

  @NotNull
  @Column(name = "identifier_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private IdentifierType identifierType;

  @Size(max = 64)
  @NotBlank
  @Column(name = "document_key", nullable = false, length = 64)
  private String documentKey;

  @Size(max = 2048)
  @Column(name = "note", length = 2048)
  private String note;

  @Column(name = "customer_id")
  private Long customerId;

  @Size(max = 255)
  @Column(name = "display_name")
  private String displayName;
}