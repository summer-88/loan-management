package com.lipalater.loan.infrastracture.loan.entity;

import com.lipalater.loan.domain.loan.enums.ChargeCalculationType;
import com.lipalater.loan.domain.loan.enums.ChargeTimeType;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "loan_charge")
public class ChargeEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @NotNull
    @Column(name = "charge_id", nullable = false)
    private Integer chargeId;

    @Column(name = "amount", precision = 16, scale = 6)
    private BigDecimal amount;

    @Size(max = 64)
    @Column(name = "charge_time_type", length = 64)
    private ChargeTimeType chargeTimeType;

    @Size(max = 128)
    @Column(name = "charge_calculation_type", length = 128)
    private ChargeCalculationType chargeCalculationType;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @ManyToOne
    @JoinColumn(name = "loan_id")
    private LoanEntity loanEntity;
}