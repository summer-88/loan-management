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
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AuditableEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 5871846141945568318L;

  @CreatedBy
  @Column(name = CREATED_BY_DB_FIELD, nullable = false, updatable = false)
  private Long createdBy;

  @CreatedDate
  @Column(name = CREATED_AT_DB_FIELD, nullable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
  private Instant createdAt;

  @LastModifiedBy
  @Column(name = LAST_MODIFIED_BY_DB_FIELD, nullable = false)
  private Long updatedBy;

  @LastModifiedDate
  @Column(name = LAST_MODIFIED_AT_DB_FIELD, nullable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
  private Instant updatedAt;

}
