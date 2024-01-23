package com.lipalater.loan.dto.loan.guarantor;

import com.lipalater.loan.dto.loan.guarantor.enums.GuarantorType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostGuarantorRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 7801021922911636112L;
  /*** Fields for capturing relationship of Guarantor with customer **/
  @Min(1)
  private Long clientRelationshipTypeId;

  /*** Fields for current customers serving as guarantors **/
  @NotNull
  private GuarantorType guarantorType;
  @Min(1)
  private Long entityId;
  @Min(1)
  private Long savingsId;
  private BigDecimal amount;

  /*** Fields for external persons serving as guarantors ***/
  private String firstname;
  private String lastname;
  private String addressLine1;
  private String addressLine2;
  private String city;
  private String state;
  private String zip;
  private String country;
  private String mobileNumber;
  private String housePhoneNumber;
  private String comment;
  private LocalDate dob;
}
