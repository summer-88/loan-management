package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.loan.paymenttype.data.PaymentTypeData;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "org_payment_type")
public class PaymentType extends AuditableEntity<PaymentType> {

  @Serial
  private static final long serialVersionUID = 6425715611240065685L;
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

  public PaymentTypeData toData() {
    return PaymentTypeData.instance(getId(), this.name, this.description, this.isCashPayment,
        this.position);
  }

}
