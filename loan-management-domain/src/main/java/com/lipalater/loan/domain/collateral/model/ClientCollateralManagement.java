package com.lipalater.loan.domain.collateral.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.loan.account.model.LoanCollateralManagement;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_client_collateral_management")
public class ClientCollateralManagement extends BaseEntity<ClientCollateralManagement> {

  @Serial
  private static final long serialVersionUID = 8352864559081037352L;

  @Column(name = "quantity", nullable = false, scale = 5, precision = 20)
  private BigDecimal quantity;

  @ManyToOne(optional = false)
  @JoinColumn(name = "client_id", nullable = false)
  private Customer client;

  @ManyToOne(optional = false)
  @JoinColumn(name = "collateral_id", nullable = false)
  private CollateralManagementDomain collateral;

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "clientCollateralManagement", fetch = FetchType.EAGER)
  private Set<LoanCollateralManagement> loanCollateralManagementSet = new HashSet<>();

  public ClientCollateralManagement() {

  }

  public ClientCollateralManagement(final BigDecimal quantity, final Customer client) {
    this.client = client;
    this.quantity = quantity;
  }

  public ClientCollateralManagement(final BigDecimal quantity) {
    this.quantity = quantity;
  }

  private ClientCollateralManagement(final BigDecimal quantity, final Customer client,
      final CollateralManagementDomain collateralManagementData) {
    this.quantity = quantity;
    this.client = client;
    this.collateral = collateralManagementData;
  }

  public static ClientCollateralManagement createNew(final BigDecimal quantity,
      final Customer client,
      final CollateralManagementDomain collateral) {
    return new ClientCollateralManagement(quantity, client, collateral);
  }

  public BigDecimal getTotal() {
    if (BigDecimal.ZERO.compareTo(this.quantity) == 0) {
      return BigDecimal.ZERO;
    }
    return this.quantity.multiply(getCollaterals().getBasePrice());
  }

  public BigDecimal getTotalCollateral(BigDecimal total) {
    if (BigDecimal.ZERO.compareTo(total) == 0) {
      return BigDecimal.ZERO;
    }
    return total.multiply(getCollaterals().getPctToBase().divide(BigDecimal.valueOf(100)));
  }

  public void updateQuantity(BigDecimal quantity) {
    this.quantity = quantity;
  }

  public void updateQuantityAfterLoanClosed(BigDecimal quantity) {
    this.quantity = this.quantity.add(quantity);
  }

  public CollateralManagementDomain getCollaterals() {
    return this.collateral;
  }

}
