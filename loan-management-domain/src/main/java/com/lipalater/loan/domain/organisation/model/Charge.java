package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.organisation.enums.ChargeAppliesTo;
import com.lipalater.loan.domain.organisation.enums.ChargeOption;
import com.lipalater.loan.domain.organisation.enums.ChargePaymentMode;
import com.lipalater.loan.domain.organisation.enums.ChargeType;
import com.lipalater.loan.domain.shared.Entity;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class Charge implements Entity<Charge,Integer>, Serializable {

    @Serial
    private static final long serialVersionUID = 7708423126448211711L;

    private Integer id;

    private String name;

    private ChargeAppliesTo chargeAppliesTo;

    private ChargeType chargeType;

    private BigDecimal amount;

    private ChargePaymentMode chargePaymentMode;

    private ChargeOption chargeOption;

    private String currencyCode;

    private Boolean isPenalty;

    private Boolean isActive;

    private Boolean allowedToOverride;

    private BigDecimal minCap;

    private BigDecimal maxCap;

    @Override
    public Integer id() {
        return id;
    }
}
