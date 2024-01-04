package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import com.lipalater.loan.infrastructure.system.entity.CodeValueEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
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
@Table(name = "m_loan_collateral")
public class LoanCollateralEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -5314953698370552330L;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_id", nullable = false)
  private LoanEntity loan;

  @ManyToOne
  @JoinColumn(name = "type_cv_id", nullable = false)
  private CodeValueEntity type;

  @Column(name = "value", scale = 6, precision = 19)
  private BigDecimal value;

  @Column(name = "description", length = 500)
  private String description;

}
