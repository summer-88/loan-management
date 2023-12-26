package com.lipalater.loan.infrastructure.accounting.entity;

import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
import com.lipalater.loan.infrastructure.organisation.entity.PaymentTypeEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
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
@Table(name = "acc_payment_detail")
public class PaymentDetailEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -5634156649249926483L;

  @NotNull
  @ManyToOne
  @JoinColumn(name = "payment_type_id", nullable = false)
  @ToString.Exclude
  private PaymentTypeEntity paymentType;

  @Column(name = "account_number", length = 64)
  private String accountNumber;

  @Column(name = "check_number", length = 64)
  private String checkNumber;

  @Column(name = "routing_code", length = 64)
  private String routingCode;

  @Column(name = "receipt_number", length = 64)
  private String receiptNumber;

  @Column(name = "bank_number", length = 64)
  private String bankNumber;
}
