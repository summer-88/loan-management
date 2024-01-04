package com.lipalater.loan.domain.customer.model;


import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.customer.enums.CustomerStatus;
import com.lipalater.loan.dto.customer.enums.CustomerType;
import com.lipalater.loan.dto.customer.enums.Gender;
import com.lipalater.loan.dto.customer.enums.MaritalStatus;
import com.lipalater.loan.dto.customer.enums.OriginChannel;
import java.io.Serial;
import java.time.LocalDate;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class Customer extends AuditableModel implements Entity<Customer, Long> {

  @Serial
  private static final long serialVersionUID = 840250984556918009L;

  /**
   * accountNo
   */
  private String accountNo;
  /**
   * externalId
   */
  private String externalId;
  /**
   * firstName
   */
  private String firstName;
  /**
   * middleName
   */
  private String middleName;
  /**
   * lastName
   */
  private String lastName;
  /**
   * displayName
   */
  private String displayName;
  /**
   * phoneNumber
   */
  private String phoneNumber;
  /**
   * email
   */
  private String email;
  /**
   * dateOfBirth
   */
  private LocalDate dateOfBirth;
  /**
   * gender
   */
  private Gender gender;
  /**
   * maritalStatus
   */
  private MaritalStatus maritalStatus;
  /**
   * status
   */
  private CustomerStatus status;
  /**
   * clientType
   */
  private CustomerType customerType;
  /**
   * countryIsoCode
   */
  private String countryIsoCode;
  /**
   * originChannel
   */
  private OriginChannel originChannel;
  /**
   * officeId
   */
  private Long officeId;
  /**
   * officeName
   */
  private String officeName;
  /**
   * staffId
   */
  private Long staffId;
  /**
   * staffName
   */
  private String staffName;
  /**
   * activationDate
   */
  private LocalDate activationDate;

  private List<CustomerIdentification> identifiers;

  @Override
  public Long id() {
    return getId();
  }

  public boolean isActivatedAfter(final LocalDate submittedOn) {
    return getActivationDate().isAfter(submittedOn);
  }

  public Office getOffice() {
    Office office = new Office();
    office.setId(getOfficeId());
    return office;
  }
}
