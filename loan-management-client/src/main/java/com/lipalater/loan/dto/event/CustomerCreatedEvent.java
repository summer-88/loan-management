package com.lipalater.loan.dto.event;

/**
 * CustomerCreatedEvent
 *
 * @author Tony Xia
 */
public class CustomerCreatedEvent{

    private String customerId;

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

}
