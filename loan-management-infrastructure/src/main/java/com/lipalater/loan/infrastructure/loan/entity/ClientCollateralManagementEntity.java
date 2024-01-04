package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import com.lipalater.loan.infrastructure.customer.entity.CustomerEntity;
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
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_client_collateral_management")
public class ClientCollateralManagementEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -8715889840905542951L;

  @Column(name = "quantity", nullable = false, scale = 5, precision = 20)
  private BigDecimal quantity;

  @ManyToOne(optional = false)
  @JoinColumn(name = "client_id", nullable = false)
  private CustomerEntity client;

  @ManyToOne(optional = false)
  @JoinColumn(name = "collateral_id", nullable = false)
  private CollateralManagementDomainEntity collateral;

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "clientCollateralManagement", fetch = FetchType.EAGER)
  private Set<LoanCollateralManagementEntity> loanCollateralManagementSet = new HashSet<>();
}
