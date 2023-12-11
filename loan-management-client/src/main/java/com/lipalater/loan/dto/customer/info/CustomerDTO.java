package com.lipalater.loan.dto.customer.info;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.lipalater.loan.dto.shared.DTO;
import java.time.LocalDate;
import lombok.Data;


@Data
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
  private String gender;

  @ExcelIgnore
  private String maritalStatus;

  @ExcelIgnore
  private String status;

  @ExcelIgnore
  private String customerType;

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
  private String originChannel;

  @ExcelIgnore
  private LocalDate activationDate;
}
