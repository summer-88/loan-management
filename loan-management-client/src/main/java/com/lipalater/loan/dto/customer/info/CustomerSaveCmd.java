package com.lipalater.loan.dto.customer.info;

import com.lipalater.loan.dto.shared.Command;
import io.swagger.v3.oas.annotations.media.Schema;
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

  @Schema(allowableValues = {"MALE", "FEMALE", "OTHER"})
  private String gender;

  @Schema(allowableValues = {"SINGLE", "MARRIED", "DIVORCED"})
  private String maritalStatus;

  @Schema(allowableValues = {"ACTIVE", "PENDING", "CLOSED", "REJECTED", "WITHDRAWN",
      "TRANSFER_IN_PROGRESS", "TRANSFER_ON_HOLD"})
  private String status;

  @Schema(allowableValues = {"EMPLOYED", "SELF_EMPLOYED"})
  private String customerType;

  private String countryIsoCode;

  @Schema(allowableValues = {"WEB", "ANDROID", "IOS", "POS", "THIRD", "OTHER"})
  private String originChannel;

  private Long officeId;

  private Long staffId;

  private String activationDate;
}
