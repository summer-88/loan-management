package com.lipalater.loan.domain.organisation.model;


import com.lipalater.loan.domain.organisation.enums.UserStatus;
import com.lipalater.loan.domain.shared.Entity;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

@Getter
@Setter
@ToString
public class User implements Entity<User,Integer>, Serializable {

    @Serial
    private static final long serialVersionUID = -6360940800952823445L;

    private Integer id;

    @Size(max = 255)
    private String userName;

    @Size(max = 255)
    private String firstName;

    @Size(max = 255)
    private String lastName;

    @Size(max = 255)
    private String email;

    @Size(max = 255)
    private String password;

    private UserStatus status;

    private Office office;

    private Staff staff;

    private Instant createdAt;

    private Integer createdBy;

    private Instant updatedAt;

    private Integer updatedBy;

    @Override
    public Integer id() {
        return id;
    }

    public boolean isEnabled() {
        return status.equals(UserStatus.ACTIVE);
    }

    public boolean isAccountNonLocked(){
        return !status.equals(UserStatus.LOCKED);
    }

}
