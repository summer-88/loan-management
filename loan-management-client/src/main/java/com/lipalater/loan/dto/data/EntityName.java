package com.lipalater.loan.dto.data;

import lombok.Getter;

@Getter
public enum EntityName {
  USER("User"),
  ROLE("Role"),
  STAFF("Staff"),
  OFFICE("Office"),
  FUND("Fund"),
  CUSTOMER("Customer"),
  CUSTOMER_BLACKLIST("Customer Blacklist"),
  CUSTOMER_IDENTIFICATION("Customer Identification"),
  LOAN("Loan"),
  CURRENCY("Currency"),
  LOAN_CHARGE("Loan Charge"),
  LOAN_PRODUCT("Loan Product"),
  LOAN_REPAYMENT("Loan Repayment"),
  LOAN_TRANSACTION("Loan Transaction"),
  CHARGE_PRODUCT("Charge Product"),
  GL_ACCOUNT("GL Account"),
  GL_CLOSURE("GL Closure"),
  ACCOUNTING_RULE("Accounting Rule"),
  JOURNAL_ENTRY("Journal Entry"),
  ACCRUAL("Accrual"),
  PAYMENT_TYPE("Payment Type"),
  FLOATING_RATE("Floating Rate"),
  RATE("Rate"),
  PRODUCT_GROUP("Product Group"),
  FINANCIAL_ACTIVITY_ACCOUNT("Financial Activity Account"),
  DEFINE_OPENING_BALANCE("Define Opening Balance"),
  PERIODIC_ACCRUAL_ACCOUNTING("Periodic Accrual Accounting"),
  CODE("Code"),
  CODE_VALUE("Code Value"),
  CONFIGURATION("Configuration"),
  CALENDAR("Calendar"),
  GUARANTOR("Guarantor"),
  ;

  private final String name;

  EntityName(String name) {
    this.name = name;
  }
}
