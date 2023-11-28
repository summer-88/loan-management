package com.lipalater.loan.infrastracture.organisation.entity;

import com.lipalater.loan.domain.common.enums.CommonStatus;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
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
@Table(name = "org_staff")
public class StaffEntity extends BaseEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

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
  @Column(name = "status", nullable = false)
  @Enumerated(EnumType.STRING)
  private CommonStatus status;

  @NotNull
  @ManyToOne(fetch = FetchType.EAGER, optional = false)
  @JoinColumn(name = "office_id", nullable = false)
  @ToString.Exclude
  private OfficeEntity office;
}