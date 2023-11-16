package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.loan.enums.ChargeCalculationType;
import com.lipalater.loan.domain.loan.enums.ChargeTimeType;
import com.lipalater.loan.domain.shared.Entity;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class LoanCharge extends BaseModel implements Entity<LoanCharge, Integer>, Serializable {
    @Serial
    private static final long serialVersionUID = -7891428079602491392L;

    private Integer id;

    private Integer loanId;

    private Integer chargeId;

    private BigDecimal amount;

    private ChargeTimeType chargeTimeType;

    private ChargeCalculationType chargeCalculationType;

    private LocalDate dueDate;

    @Override
    public Integer id() {
        return null;
    }
}
