package com.lipalater.loan.dto;

import com.lipalater.loan.dto.shared.Query;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoanListByStatusQry extends Query {

    @NotBlank
    private String stateName;

    private Integer officeId;

    private Integer loanOfficerId;

    @Override
    public void getExecutor() {

    }
}
