package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import java.io.Serial;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class LoanProductVariableInstallmentConfig extends BaseModel {

    @Serial
    private static final long serialVersionUID = 6107196543958879357L;

    private LoanProduct loanProduct;

    private Integer minimumGap;

    private Integer maximumGap;

    protected LoanProductVariableInstallmentConfig() {

    }

    public LoanProductVariableInstallmentConfig(final LoanProduct loanProduct, final Integer minimumGap, final Integer maximumGap) {
        this.loanProduct = loanProduct;
        this.minimumGap = minimumGap;
        this.maximumGap = maximumGap;
    }

}
