package com.lipalater.loan.domain.collateral.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.system.model.CodeValue;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;

@Getter
@Setter
public class LoanCollateral extends BaseModel {

  private Loan loan;

  private CodeValue type;

  private BigDecimal value;

  private String description;

  protected LoanCollateral() {
    //
  }

  private LoanCollateral(final Loan loan, final CodeValue collateralType, final BigDecimal value,
      final String description) {
    this.loan = loan;
    this.type = collateralType;
    this.value = value;
    this.description = StringUtils.defaultIfEmpty(description, null);
  }

  public static LoanCollateral from(final CodeValue collateralType, final BigDecimal value,
      final String description) {
    return new LoanCollateral(null, collateralType, value, description);
  }

  public void assembleFrom(final CodeValue collateralType, final BigDecimal value,
      final String description) {
    this.type = collateralType;
    this.description = description;
    this.value = value;
  }

  public void associateWith(final Loan loan) {
    this.loan = loan;
  }


  public void setCollateralType(final CodeValue type) {
    this.type = type;
  }

  /*
   * @Override public boolean equals(final Object obj) { if (obj == null) { return false; } if (obj == this) { return
   * true; } if (obj.getClass() != getClass()) { return false; } final LoanCollateral rhs = (LoanCollateral) obj;
   * return new EqualsBuilder().appendSuper(super.equals(obj)) // .append(getId(), rhs.getId()) //
   * .append(this.type.getId(), rhs.type.getId()) // .append(this.description, rhs.description) // .append(this.value,
   * this.value)// .isEquals(); }
   *
   * @Override public int hashCode() { return new HashCodeBuilder(3, 5) // .append(getId()) //
   * .append(this.type.getId()) // .append(this.description) // .append(this.value)// .toHashCode(); }
   */
}
