package com.lipalater.loan.dto.loan.product.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum LoanProductParamType {

    INVALID(0, "LoanProductParamType.invalid"), //
    PRINCIPAL(1, "LoanProductParamType.principal"), //
    INTEREST_RATE(2, "LoanProductParamType.interest.rate"), //
    REPAYMENT(3, "LoanProductParamType.repayment"); //

    private final Integer value;
    private final String code;

    public static LoanProductParamType fromInt(final Integer chargeTime) {
        LoanProductParamType loanProductParamType = LoanProductParamType.INVALID;
        if (chargeTime != null) {
          loanProductParamType = switch (chargeTime) {
            case 1 -> PRINCIPAL;
            case 2 -> INTEREST_RATE;
            case 3 -> REPAYMENT;
            default -> INVALID;
          };
        }
        return loanProductParamType;
    }

    public boolean isParamTypePrincipal() {
        return LoanProductParamType.PRINCIPAL.getValue().equals(this.value);
    }

    public boolean isParamTypeInterestTate() {
        return LoanProductParamType.INTEREST_RATE.getValue().equals(this.value);
    }

    public boolean isParamTypeRepayment() {
        return LoanProductParamType.REPAYMENT.getValue().equals(this.value);
    }

}
