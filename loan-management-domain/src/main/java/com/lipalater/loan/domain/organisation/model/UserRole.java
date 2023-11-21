package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.shared.Entity;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
@Builder
public class UserRole implements Entity<UserRole,Integer>, Serializable {

    @Serial
    private static final long serialVersionUID = -2176217320514450458L;

    private Integer id;

    private User user;

    private Role role;

    @Override
    public Integer id() {
        return id;
    }
}
