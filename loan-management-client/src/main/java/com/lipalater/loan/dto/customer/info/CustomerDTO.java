package com.lipalater.loan.dto.customer.info;

import com.lipalater.loan.dto.shared.DTO;
import java.time.LocalDate;
import lombok.Data;


@Data
public class CustomerDTO extends DTO {

  /**
   * id
   */
  private Long id;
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
  private String gender;
  /**
   * maritalStatus
   */
  private String maritalStatus;
  /**
   * status
   */
  private String status;
  /**
   * clientType
   */
  private String customerType;
  /**
   * countryIsoCode
   */
  private String countryIsoCode;
  /**
   * officeId
   */
  private Integer officeId;
  /**
   * officeName
   */
  private String officeName;
  /**
   * staffId
   */
  private Integer staffId;
  /**
   * staffName
   */
  private String staffName;
  /**
   * originChannel
   */
  private String originChannel;
  /**
   * activationDate
   */
  private LocalDate activationDate;
}
