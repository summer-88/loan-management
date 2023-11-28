package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.enums.CommonStatus;
import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.Data;

@Data
public class Staff extends BaseModel implements Entity<Staff, Integer>, Serializable {

  @Serial
  private static final long serialVersionUID = 8028060970914332724L;

  private Integer id;

  private String firstName;

  private String lastName;

  private String accountNbr;

  private Boolean isLoanOfficer;

  private Office office;

  private LocalDate joiningDate;

  private CommonStatus status = CommonStatus.ACTIVE;

  @Override
  public Integer id() {
    return id;
  }
}
