package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

@Data
public class Staff extends BaseModel implements Entity<Staff, Integer>, Serializable {
    @Serial
    private static final long serialVersionUID = 8028060970914332724L;

    private Integer id;

    private Integer officeId;

    private Integer userId;

    @Size(max = 255)
    private String firstName;

    @Size(max = 255)
    private String lastName;

    @Size(max = 255)
    private String displayName;

    @Size(max = 255)
    private String phoneNumber;

    @Size(max = 255)
    private String externalId;

    private Boolean isLoanOfficer;

    private Boolean isActive;

    private LocalDate joiningDate;
    @Override
    public Integer id() {
        return id;
    }
}
