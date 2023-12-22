package com.lipalater.loan.infrastructure.customer.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import com.lipalater.loan.infrastructure.organisation.entity.UserEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
import java.time.Instant;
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
@Table(name = "customer_auditable", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"customer_id"}, name = "customer_id_UNIQUE")})
public class CustomerAuditableEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -5538032279844988126L;

  @ToString.Exclude
  @Column(name = "customer_id", unique = true)
  private Long customerId;

  @Column(name = "closure_reason")
  private String closureReason;

  @Column(name = "closed_on")
  private Instant closedOn;

  @ManyToOne
  @ToString.Exclude
  @JoinColumn(name = "closed_by")
  private UserEntity closedBy;

  @Column(name = "reject_reason")
  private String rejectionReason;

  @Column(name = "rejected_on")
  private Instant rejectedOn;

  @ManyToOne
  @ToString.Exclude
  @JoinColumn(name = "rejected_by")
  private UserEntity rejectedBy;

  @Column(name = "withdraw_reason")
  private String withdrawalReason;

  @Column(name = "withdrawn_on")
  private Instant withdrawnOn;

  @ManyToOne
  @ToString.Exclude
  @JoinColumn(name = "withdraw_by")
  private UserEntity withdrawnBy;

  @Column(name = "reactivated_on")
  private Instant reactivatedOn;

  @ManyToOne
  @ToString.Exclude
  @JoinColumn(name = "reactivated_by")
  private UserEntity reactivatedBy;

  @Column(name = "submitted_on")
  private Instant submittedOn;

  @ManyToOne
  @ToString.Exclude
  @JoinColumn(name = "activatedon_userid")
  private UserEntity activatedBy;

  @Column(name = "reopened_on")
  private Instant reopenedOn;

  @ManyToOne
  @ToString.Exclude
  @JoinColumn(name = "reopened_by")
  private UserEntity reopenedBy;
}
