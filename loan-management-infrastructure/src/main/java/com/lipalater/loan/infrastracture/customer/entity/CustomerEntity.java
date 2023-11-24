package com.lipalater.loan.infrastracture.customer.entity;

import com.lipalater.loan.domain.customer.enums.CustomerStatus;
import com.lipalater.loan.domain.customer.enums.CustomerType;
import com.lipalater.loan.domain.customer.enums.Gender;
import com.lipalater.loan.domain.customer.enums.MaritalStatus;
import com.lipalater.loan.domain.customer.enums.OriginChannel;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
@Table(name = "customer")
public class CustomerEntity extends BaseEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Size(max = 255)
  @Column(name = "account_no")
  private String accountNo;

  @Size(max = 255)
  @Column(name = "external_id")
  private String externalId;

  @Size(max = 255)
  @Column(name = "first_name")
  private String firstName;

  @Size(max = 255)
  @Column(name = "middle_name")
  private String middleName;

  @Size(max = 255)
  @Column(name = "last_name")
  private String lastName;

  @Size(max = 255)
  @Column(name = "display_name")
  private String displayName;

  @Size(max = 255)
  @Column(name = "phone_number")
  private String phoneNumber;

  @Size(max = 255)
  @Column(name = "email")
  private String email;

  @Column(name = "date_of_birth")
  private LocalDate dateOfBirth;

  @Enumerated(EnumType.STRING)
  @Column(name = "gender")
  private Gender gender;

  @Enumerated(EnumType.STRING)
  @Column(name = "marital_status")
  private MaritalStatus maritalStatus;

  @Enumerated(EnumType.STRING)
  @Column(name = "status")
  private CustomerStatus status;

  @Enumerated(EnumType.STRING)
  @Column(name = "customer_type")
  private CustomerType customerType;

  @Size(max = 255)
  @Column(name = "country_iso_code")
  private String countryIsoCode;

  @Enumerated(EnumType.STRING)
  @Column(name = "origin_channel")
  private OriginChannel originChannel;

  @Column(name = "office_id")
  private Integer officeId;

  @Column(name = "staff_id")
  private Integer staffId;

}