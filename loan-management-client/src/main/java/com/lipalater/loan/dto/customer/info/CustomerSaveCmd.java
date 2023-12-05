package com.lipalater.loan.dto.customer.info;

import com.lipalater.loan.dto.shared.Command;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerSaveCmd extends Command {

  private String accountNo;

  private String externalId;

  @NotBlank
  private String firstName;

  private String middleName;

  @NotBlank
  private String lastName;

  @NotBlank
  private String phoneNumber;

  private String email;

  private String dateOfBirth;

  private String gender;

  private String maritalStatus;

  private String status;

  private String customerType;

  private String countryIsoCode;

  private String originChannel;

  private Long officeId;

  private Long staffId;

  private String activationDate;
}
