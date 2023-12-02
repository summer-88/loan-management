package com.lipalater.loan.infrastracture.loan.entity;

import com.lipalater.loan.domain.loan.enums.FutureInstallmentAllocationRule;
import com.lipalater.loan.domain.loan.enums.PaymentAllocationTransactionType;
import com.lipalater.loan.domain.loan.enums.PaymentAllocationType;
import com.lipalater.loan.infrastracture.common.entity.AbstractAuditableCustom;
import com.lipalater.loan.infrastracture.loan.convert.AllocationTypeListConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
import java.util.List;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "loan_product_payment_allocation_rule", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "loan_product_id", "transaction_type" }, name = "uq_m_loan_product_payment_allocation_rule") })
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class LoanProductPaymentAllocationRuleEntity extends AbstractAuditableCustom {

    @Serial
    private static final long serialVersionUID = -5258997460754532538L;

    @ManyToOne
    @JoinColumn(name = "loan_product_id", nullable = false)
    private LoanProductEntity loanProduct;

    @Column(name = "transaction_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentAllocationTransactionType transactionType;

    @Convert(converter = AllocationTypeListConverter.class)
    @Column(name = "allocation_types", nullable = false)
    private List<PaymentAllocationType> allocationTypes;

    @Enumerated(EnumType.STRING)
    @Column(name = "future_installment_allocation_rule", nullable = false)
    private FutureInstallmentAllocationRule futureInstallmentAllocationRule;
}
