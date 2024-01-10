package com.lipalater.loan.dto.customer.info;

import com.lipalater.loan.dto.customer.enums.CustomerStatus;
import com.lipalater.loan.dto.customer.enums.CustomerType;
import com.lipalater.loan.dto.customer.enums.Gender;
import com.lipalater.loan.dto.customer.enums.MaritalStatus;
import com.lipalater.loan.dto.customer.enums.OriginChannel;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostCustomerRequest")
public class PostCustomerRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 1388215005160672425L;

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
