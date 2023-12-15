package com.lipalater.loan.dto.customer.info;

import com.lipalater.loan.dto.customer.enums.CustomerStatus;
import com.lipalater.loan.dto.customer.enums.CustomerType;
import com.lipalater.loan.dto.customer.enums.Gender;
import com.lipalater.loan.dto.customer.enums.MaritalStatus;
import com.lipalater.loan.dto.customer.enums.OriginChannel;
import com.lipalater.loan.dto.shared.Command;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

  private Gender gender;

  private MaritalStatus maritalStatus;

  @NotNull
  private CustomerStatus status;

  private CustomerType customerType;

  private String countryIsoCode;

  private OriginChannel originChannel;

  private Long officeId;

  private Long staffId;

  private String activationDate;
}
