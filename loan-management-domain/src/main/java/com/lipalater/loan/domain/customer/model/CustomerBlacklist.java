package com.lipalater.loan.domain.customer.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.customer.enums.IdentifierType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "customer_blacklist")
public class CustomerBlacklist extends AuditableEntity<CustomerBlacklist> {

  @Serial
  private static final long serialVersionUID = 2943418626294604582L;

  @NotNull
  @Enumerated(EnumType.STRING)
  @Column(name = "identifier_type", nullable = false)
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
