package com.lipalater.loan.domain.customer.model;

import com.lipalater.loan.domain.shared.Identity;

import java.io.Serial;

public class CustomerId extends Identity {

    @Serial
    private static final long serialVersionUID = -2149553417016230147L;

    public CustomerId(){
        super();
    }

    public CustomerId(String id){
        super(id);
    }

    @Override
    protected String getPrefix() {
        return null;
    }
}
