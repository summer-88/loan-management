package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.loan.paymentdetail.data.PaymentDetailData;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.dto.loan.paymenttype.data.PaymentTypeData;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@NoArgsConstructor
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_payment_detail")
public class PaymentDetail extends BaseEntity<PaymentDetail> {

  @Serial
  private static final long serialVersionUID = -7206000234806999980L;
  @NotNull
  @ManyToOne
  @JoinColumn(name = "payment_type_id", nullable = false)
  private PaymentType paymentType;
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

  private PaymentDetail(final PaymentType paymentType, final String accountNumber,
      final String checkNumber, final String routingCode, final String receiptNumber,
      final String bankNumber) {
    this.paymentType = paymentType;
    this.accountNumber = accountNumber;
    this.checkNumber = checkNumber;
    this.routingCode = routingCode;
    this.receiptNumber = receiptNumber;
    this.bankNumber = bankNumber;
  }

  public static PaymentDetail generatePaymentDetail(final PaymentType paymentType,
      String accountNumber, String checkNumber, String routingCode, String receiptNumber,
      String bankNumber) {
    return new PaymentDetail(paymentType, accountNumber, checkNumber,
        routingCode, receiptNumber, bankNumber);
  }

  public PaymentDetailData toData() {
    final PaymentTypeData paymentTypeData = this.paymentType.toData();
    return new PaymentDetailData(getId(), paymentTypeData,
        this.accountNumber, this.checkNumber,
        this.routingCode, this.receiptNumber, this.bankNumber);
  }
}
