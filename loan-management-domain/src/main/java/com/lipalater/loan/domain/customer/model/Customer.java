package com.lipalater.loan.domain.customer.model;


import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.dto.customer.enums.CustomerStatus;
import com.lipalater.loan.dto.customer.enums.CustomerType;
import com.lipalater.loan.dto.customer.enums.Gender;
import com.lipalater.loan.dto.customer.enums.MaritalStatus;
import com.lipalater.loan.dto.customer.enums.OriginChannel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
import java.time.LocalDate;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Setter
@Getter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "customer", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"account_no"}, name = "account_no_UNIQUE"),
    @UniqueConstraint(columnNames = {"phone_number"}, name = "phone_number_UNIQUE"),
    @UniqueConstraint(columnNames = {"email"}, name = "email_UNIQUE")})
public class Customer extends AuditableEntity<Customer> {

  @Serial
  private static final long serialVersionUID = 840250984556918009L;
  @Column(name = "account_no", length = 20, unique = true, nullable = false)
  private String accountNo;
  @Column(name = "external_id", length = 128, unique = true)
  private String externalId;
  @Column(name = "first_name", length = 64)
  private String firstName;
  @Column(name = "middle_name", length = 64)
  private String middleName;
  @Column(name = "last_name", length = 64)
  private String lastName;
  @Column(name = "display_name", length = 128, nullable = false)
  private String displayName;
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
  @Column(name = "status", nullable = false)
  private CustomerStatus status;
  @Enumerated(EnumType.STRING)
  @Column(name = "customer_type")
  private CustomerType customerType;
  @Column(name = "country_iso_code", length = 8)
  private String countryIsoCode;
  @Enumerated(EnumType.STRING)
  @Column(name = "origin_channel")
  private OriginChannel originChannel;

  @ManyToOne
  @JoinColumn(name = "office_id", nullable = false)
  private Office office;

  @ManyToOne
  @JoinColumn(name = "staff_id")
  private Staff staff;

  @Column(name = "activation_date")
  private LocalDate activationDate;

  @Column(name = "office_joining_date", nullable = true)
  private LocalDate officeJoiningDate;

  @OneToMany(mappedBy = "customer")
  private List<CustomerIdentification> identifiers;

  public boolean isActivatedAfter(final LocalDate submittedOn) {
    return getActivationDate().isAfter(submittedOn);
  }

  public boolean isClosed() {
    return this.status.isClosed();
  }

  public boolean isActive() {
    return this.status.isActive();
  }
}
