package com.lipalater.loan.infrastracture.common.entity;

import static com.lipalater.loan.infrastracture.common.constant.AuditableFieldsConstants.CREATED_AT_DB_FIELD;
import static com.lipalater.loan.infrastracture.common.constant.AuditableFieldsConstants.CREATED_BY_DB_FIELD;
import static com.lipalater.loan.infrastracture.common.constant.AuditableFieldsConstants.LAST_MODIFIED_AT_DB_FIELD;
import static com.lipalater.loan.infrastracture.common.constant.AuditableFieldsConstants.LAST_MODIFIED_BY_DB_FIELD;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import java.io.Serial;
import java.time.Instant;
import java.util.Optional;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import org.springframework.data.domain.Auditable;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AuditableEntity extends BaseEntity implements
    Auditable<Long, Long, Instant> {

  @Serial
  private static final long serialVersionUID = 5871846141945568318L;

  @Column(name = CREATED_BY_DB_FIELD, nullable = false, updatable = false)
  @Setter(onMethod = @__(@Override))
  private Long createdBy;

  @Column(name = CREATED_AT_DB_FIELD, nullable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
  @Setter(onMethod = @__(@Override))
  private Instant createdDate;

  @Column(name = LAST_MODIFIED_BY_DB_FIELD, nullable = false)
  @Setter(onMethod = @__(@Override))
  private Long lastModifiedBy;

  @Column(name = LAST_MODIFIED_AT_DB_FIELD, nullable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
  @Setter(onMethod = @__(@Override))
  private Instant lastModifiedDate;


  @NonNull
  @Override
  public Optional<Long> getCreatedBy() {
    return Optional.ofNullable(this.createdBy);
  }

  @NonNull
  @Override
  public Optional<Instant> getCreatedDate() {
    return Optional.ofNullable(this.createdDate);
  }

  @NonNull
  @Override
  public Optional<Long> getLastModifiedBy() {
    return Optional.ofNullable(this.lastModifiedBy);
  }

  @NonNull
  @Override
  public Optional<Instant> getLastModifiedDate() {
    return Optional.ofNullable(this.lastModifiedDate);
  }
}
