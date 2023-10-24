package com.lipalater.loan.infrastracture.organisation.entity;

import com.lipalater.loan.domain.organisation.enums.ChargeAppliesTo;
import com.lipalater.loan.domain.organisation.enums.ChargeOption;
import com.lipalater.loan.domain.organisation.enums.ChargePaymentMode;
import com.lipalater.loan.domain.organisation.enums.ChargeType;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "org_charges")
public class ChargeEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 255)
    @NotBlank
    @Column(name = "name", nullable = false)
    private String name;

    @Size(max = 255)
    @Column(name = "charge_applies_to")
    private ChargeAppliesTo chargeAppliesTo;

    @Size(max = 128)
    @Column(name = "charge_type", length = 128)
    private ChargeType chargeType;

    @NotNull
    @Column(name = "amount", nullable = false, precision = 16, scale = 2)
    private BigDecimal amount;

    @Size(max = 64)
    @Column(name = "charge_payment_mode", length = 64)
    private ChargePaymentMode chargePaymentMode;

    @Size(max = 64)
    @Column(name = "charge_option", length = 64)
    private ChargeOption chargeOption;

    @Size(max = 16)
    @NotBlank
    @Column(name = "currency_code", nullable = false, length = 16)
    private String currencyCode;

    @NotNull
    @Column(name = "is_penalty", nullable = false)
    private Boolean isPenalty;

    @NotNull
    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @NotNull
    @Column(name = "allowed_to_override", nullable = false)
    private Boolean allowedToOverride;

    @Column(name = "min_cap", precision = 16, scale = 2)
    private BigDecimal minCap;

    @Column(name = "max_cap", precision = 16, scale = 2)
    private BigDecimal maxCap;
}