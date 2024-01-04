package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.loan.paymentdetail.data.PaymentDetailData;
import com.lipalater.loan.domain.loan.paymenttype.data.PaymentTypeData;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PaymentDetail extends AuditableModel implements Entity<PaymentDetail, Long> {

  @Serial
  private static final long serialVersionUID = -7206000234806999980L;

  private PaymentType paymentType;

  private String accountNumber;

  private String checkNumber;

  private String routingCode;

  private String receiptNumber;

  private String bankNumber;

  public PaymentDetailData toData() {
    final PaymentTypeData paymentTypeData = this.paymentType.toData();
    final PaymentDetailData paymentDetailData = new PaymentDetailData(getId(), paymentTypeData,
        this.accountNumber, this.checkNumber,
        this.routingCode, this.receiptNumber, this.bankNumber);
    return paymentDetailData;
  }

  @Override
  public Long id() {
    return getId();
  }
}
