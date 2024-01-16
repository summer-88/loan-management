package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.data.CommonStatus;
import com.lipalater.loan.dto.organization.staff.data.StaffData;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Setter
@Getter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "org_staff")
public class Staff extends AuditableEntity<Staff> {

  @Serial
  private static final long serialVersionUID = 8028060970914332724L;
  @Size(max = 64)
  @Column(name = "first_name")
  private String firstName;
  @Size(max = 64)
  @Column(name = "last_name")
  private String lastName;
  @Size(max = 64)
  @Column(name = "account_nbr")
  private String accountNbr;
  @Column(name = "is_loan_officer")
  private Boolean isLoanOfficer;
  @Column(name = "joining_date")
  private LocalDate joiningDate;
  @NotNull
  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false)
  private CommonStatus status = CommonStatus.ACTIVE;
  @NotNull
  @ManyToOne(fetch = FetchType.EAGER, optional = false)
  @JoinColumn(name = "office_id", nullable = false)
  private Office office;


  public StaffData toData() {
    return new StaffData(
        getId(),
        getFirstName(),
        getLastName(),
        getAccountNbr(),
        getIsLoanOfficer(),
        getJoiningDate(),
        getStatus(),
        getOffice().toData()
    );
  }
}
