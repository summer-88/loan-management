package com.lipalater.loan.dto.loan.guarantor.enums;

import lombok.Getter;

@Getter
public enum GuarantorType {

    CUSTOMER(1, "guarantor.existing.customer"),
    STAFF(2, "guarantor.staff"),
    EXTERNAL(3, "guarantor.external");

    private final Integer value;
    private final String code;

    GuarantorType(final Integer value, final String code) {
        this.value = value;
        this.code = code;
    }

    public static GuarantorType fromInt(final int i) {
        return switch (i) {
            case 1 -> CUSTOMER;
            case 2 -> STAFF;
            case 3 -> EXTERNAL;
            default -> throw new IllegalArgumentException("Unknown guarantor type");
        };
    }

    public boolean isCustomer() {
        return this.value.equals(GuarantorType.CUSTOMER.getValue());
    }

    public boolean isStaff() {
        return this.value.equals(GuarantorType.STAFF.getValue());
    }

}
