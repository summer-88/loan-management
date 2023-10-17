package com.lipalater.loan.domain.customer.enums;

import com.lipalater.loan.domain.shared.ValueObject;

public enum CustomerStatus implements ValueObject<CustomerStatus> {
    ;

    @Override
    public boolean sameValueAs(CustomerStatus other) {
        return this.equals(other);
    }
}
