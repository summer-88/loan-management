package com.lipalater.loan.dto.customer.info;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.lipalater.loan.dto.customer.enums.CustomerStatus;
import com.lipalater.loan.dto.customer.enums.CustomerType;
import com.lipalater.loan.dto.customer.enums.Gender;
import com.lipalater.loan.dto.customer.enums.MaritalStatus;
import com.lipalater.loan.dto.customer.enums.OriginChannel;
import com.lipalater.loan.dto.shared.DTO;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerDTO extends DTO {

  @ExcelProperty("clientId")
  private Long id;

  @ExcelIgnore
  private String accountNo;

  @ExcelIgnore
  private String externalId;

  @ExcelIgnore
  private String firstName;

  @ExcelIgnore
  private String middleName;

  @ExcelIgnore
  private String lastName;

  @ExcelProperty("displayName")
  private String displayName;

  @ExcelIgnore
  private String phoneNumber;

  @ExcelIgnore
  private String email;

  @ExcelIgnore
  private LocalDate dateOfBirth;

  @ExcelIgnore
  private Gender gender;

  @ExcelIgnore
  private MaritalStatus maritalStatus;

  @ExcelIgnore
  private CustomerStatus status;

  @ExcelIgnore
  private CustomerType customerType;

  @ExcelIgnore
  private String countryIsoCode;

  @ExcelIgnore
  private Integer officeId;

  @ExcelProperty("branchName")
  private String officeName;

  @ExcelIgnore
  private Integer staffId;

  @ExcelIgnore
  private String staffName;

  @ExcelIgnore
  private OriginChannel originChannel;

  @ExcelIgnore
  private LocalDate activationDate;
}
