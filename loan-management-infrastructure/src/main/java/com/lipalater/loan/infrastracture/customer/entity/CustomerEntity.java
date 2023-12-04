package com.lipalater.loan.infrastracture.customer.entity;


import com.lipalater.loan.domain.customer.enums.CustomerStatus;
import com.lipalater.loan.domain.customer.enums.CustomerType;
import com.lipalater.loan.domain.customer.enums.Gender;
import com.lipalater.loan.domain.customer.enums.MaritalStatus;
import com.lipalater.loan.domain.customer.enums.OriginChannel;
import com.lipalater.loan.infrastracture.common.entity.AuditableEntity;
import com.lipalater.loan.infrastracture.organisation.entity.OfficeEntity;
import com.lipalater.loan.infrastracture.organisation.entity.StaffEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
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
@Table(name = "customer", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"account_no"}, name = "account_no_UNIQUE"),
    @UniqueConstraint(columnNames = {"phone_number"}, name = "phone_number_UNIQUE"),
    @UniqueConstraint(columnNames = {"email"}, name = "email_UNIQUE")})
public class CustomerEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -6592564601119129793L;

  @Column(name = "account_no", length = 20, unique = true, nullable = false)
  private String accountNumber;

  @Column(name = "external_id", length = 128, unique = true)
  private String externalId;

  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false)
  private CustomerStatus status;

  @Column(name = "activation_date")
  private LocalDate activationDate;

  @Column(name = "first_name", length = 64)
  private String firstName;

  @Column(name = "middle_name", length = 64)
  private String middleName;

  @Column(name = "last_name", length = 64)
  private String lastName;

  @Column(name = "display_name", length = 128, nullable = false)
  private String displayName;

  @Column(name = "country_iso_code", length = 8)
  private String countryIsoCode;

  @Column(name = "phone_number", length = 64, unique = true)
  private String phoneNumber;

  @Column(name = "email", length = 128, unique = true)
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
  @Column(name = "customer_type")
  private CustomerType customerType;

  @Column(name = "default_savings_product")
  private Long savingsProductId;

  @Column(name = "default_savings_account")
  private Long savingsAccountId;

  @Enumerated(EnumType.STRING)
  @Column(name = "origin_channel")
  private OriginChannel originChannel;

  @ToString.Exclude
  @ManyToOne
  @JoinColumn(name = "office_id", nullable = false)
  private OfficeEntity office;

  @ToString.Exclude
  @ManyToOne
  @JoinColumn(name = "staff_id")
  private StaffEntity staff;
}