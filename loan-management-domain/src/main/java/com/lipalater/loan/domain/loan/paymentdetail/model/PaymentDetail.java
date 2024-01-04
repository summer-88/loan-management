package com.lipalater.loan.domain.loan.paymentdetail.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.loan.paymentdetail.data.PaymentDetailData;
import com.lipalater.loan.domain.loan.paymenttype.data.PaymentTypeData;
import com.lipalater.loan.domain.organisation.model.PaymentType;


public final class PaymentDetail extends BaseModel {

  private PaymentType paymentType;

  private String accountNumber;

  private String checkNumber;

  private String routingCode;

  private String receiptNumber;

  private String bankNumber;

  PaymentDetail() {

  }

  private PaymentDetail(final PaymentType paymentType, final String accountNumber,
      final String checkNumber, final String routingCode,
      final String receiptNumber, final String bankNumber) {
    this.paymentType = paymentType;
    this.accountNumber = accountNumber;
    this.checkNumber = checkNumber;
    this.routingCode = routingCode;
    this.receiptNumber = receiptNumber;
    this.bankNumber = bankNumber;
  }

  public static PaymentDetail instance(final PaymentType paymentType, final String accountNumber,
      final String checkNumber,
      final String routingCode, final String receiptNumber, final String bankNumber) {
    return new PaymentDetail(paymentType, accountNumber, checkNumber, routingCode, receiptNumber,
        bankNumber);
  }

  public PaymentDetailData toData() {
    final PaymentTypeData paymentTypeData = this.paymentType.toData();
    final PaymentDetailData paymentDetailData = new PaymentDetailData(getId(), paymentTypeData,
        this.accountNumber, this.checkNumber,
        this.routingCode, this.receiptNumber, this.bankNumber);
    return paymentDetailData;
  }

  public PaymentType getPaymentType() {
    return this.paymentType;
  }

  public String getReceiptNumber() {
    return this.receiptNumber;
  }

  public String getRoutingCode() {
    return routingCode;
  }
}
