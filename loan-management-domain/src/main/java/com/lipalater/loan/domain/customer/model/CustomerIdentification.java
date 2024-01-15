package com.lipalater.loan.domain.customer.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.customer.enums.IdentifierType;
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
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.springframework.data.annotation.Transient;

@Setter
@Getter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "customer_identification")
public class CustomerIdentification extends AuditableEntity<CustomerIdentification> {

  @Serial
  private static final long serialVersionUID = 840250984556918009L;
  @Transient
  private Long customerId;

  @ManyToOne
  @JoinColumn(name = "customer_id")
  private Customer customer;
  @NotNull
  @Column(name = "identifier_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private String displayName;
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
