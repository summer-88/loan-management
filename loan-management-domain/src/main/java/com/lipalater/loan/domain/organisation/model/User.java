package com.lipalater.loan.domain.organisation.model;


import com.lipalater.loan.domain.shared.Entity;

import java.io.Serial;
import java.io.Serializable;

public class User implements Entity<User,Integer>, Serializable {

    @Serial
    private static final long serialVersionUID = -6360940800952823445L;

    @Override
    public Integer id() {
        return null;
    }
}
