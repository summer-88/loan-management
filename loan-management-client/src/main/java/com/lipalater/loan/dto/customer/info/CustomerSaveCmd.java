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

  @Schema(allowableValues = {"Male", "Female", "Other"})
  private String gender;

  @Schema(allowableValues = {"Single", "Married", "Divorced"})
  private String maritalStatus;

  @Schema(allowableValues = {"Active", "Pending", "Closed", "Rejected", "Withdrawn",
      "Transfer In Progress", "Transfer On Hold"})
  private String status;

  @Schema(allowableValues = {"Employed", "Self Employed"})
  private String customerType;

  private String countryIsoCode;

  @Schema(allowableValues = {"Web", "Android", "IOS", "Pos", "Third", "Other"})
  private String originChannel;

  private Long officeId;

  private Long staffId;

  private String activationDate;
}
