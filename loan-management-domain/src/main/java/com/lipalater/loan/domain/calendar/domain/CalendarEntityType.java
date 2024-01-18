package com.lipalater.loan.domain.calendar.domain;

import lombok.Getter;

@Getter
public enum CalendarEntityType {

  INVALID(0, "calendarEntityType.invalid"), //
  CLIENTS(1, "calendarEntityType.clients"), //
  GROUPS(2, "calendarEntityType.groups"), //
  LOANS(3, "calendarEntityType.loans"), //
  CENTERS(4, "calendarEntityType.centers"), //
  SAVINGS(5, "calendarEntityType.savings"), //
  LOAN_RECALCULATION_REST_DETAIL(6, "calendarEntityType.loan.recalculation.rest.detail"), //
  LOAN_RECALCULATION_COMPOUNDING_DETAIL(7,
      "calendarEntityType.loan.recalculation.compounding.detail");

  private final Integer value;
  private final String code;

  CalendarEntityType(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public static CalendarEntityType fromInt(final int i) {
    return switch (i) {
      case 1 -> CLIENTS;
      case 2 -> GROUPS;
      case 3 -> LOANS;
      case 4 -> CENTERS;
      case 5 -> SAVINGS;
      case 6 -> LOAN_RECALCULATION_REST_DETAIL;
      case 7 -> LOAN_RECALCULATION_COMPOUNDING_DETAIL;
      default -> INVALID;
    };
  }

  public static boolean isGroup(final Integer value) {
    return CalendarEntityType.GROUPS.value.equals(value);
  }

  public static boolean isGroup(final String name) {
    return CalendarEntityType.GROUPS.name().equalsIgnoreCase(name);
  }

  public static boolean isCenter(final Integer value) {
    return CalendarEntityType.CENTERS.value.equals(value);
  }

  public static boolean isCenter(final String name) {
    return CalendarEntityType.CENTERS.name().equalsIgnoreCase(name);
  }

  public static boolean isLoan(final Integer value) {
    return CalendarEntityType.LOANS.value.equals(value);
  }

  public static boolean isLoan(final String name) {
    return CalendarEntityType.LOANS.name().equalsIgnoreCase(name);
  }

  public static boolean isClient(final Integer value) {
    return CalendarEntityType.CLIENTS.value.equals(value);
  }

  public static boolean isClient(final String name) {
    return CalendarEntityType.CLIENTS.name().equalsIgnoreCase(name);
  }

  public static CalendarEntityType getEntityType(String entityType) {
    return switch (entityType.toLowerCase()) {
      case "clients" -> CLIENTS;
      case "groups" -> GROUPS;
      case "loans" -> LOANS;
      case "centers" -> CENTERS;
      case "savings" -> SAVINGS;
      case "loan_recalculation_rest_detail" -> LOAN_RECALCULATION_REST_DETAIL;
      case "loan_recalculation_compounding_detail" -> LOAN_RECALCULATION_COMPOUNDING_DETAIL;
      default -> INVALID;
    };
  }

  public static boolean isSavings(final Integer value) {
    return CalendarEntityType.SAVINGS.value.equals(value);
  }

  public static boolean isSavings(final String name) {
    return CalendarEntityType.SAVINGS.name().equalsIgnoreCase(name);
  }

  public boolean isCenter() {
    return this.value.equals(CalendarEntityType.CENTERS.getValue());
  }

  public boolean isGroup() {
    return this.value.equals(CalendarEntityType.GROUPS.getValue());
  }

  public boolean isLoan() {
    return this.value.equals(CalendarEntityType.LOANS.getValue());
  }

  public boolean isClient() {
    return this.value.equals(CalendarEntityType.CLIENTS.getValue());
  }

  public boolean isSavings() {
    return this.value.equals(CalendarEntityType.SAVINGS.getValue());
  }

}
