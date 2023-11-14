package com.lipalater.loan.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@Data
@Schema
public class CustomerCreate {
    /**
     * officeId
     */
    @Schema()
    private Integer officeId;

    /**
     * accountNo
     */
    @Schema
    private String accountNo;
    /**
     * externalId
     */
    @Schema
    private String externalId;
    /**
     * firstName
     */
    @Schema(requiredMode = REQUIRED)
    private String firstName;
    /**
     * middleName
     */
    @Schema
    private String middleName;
    /**
     * lastName
     */
    @Schema
    private String lastName;
    /**
     * displayName
     */
    @Schema
    private String displayName;
    /**
     * phoneNumber
     */
    @Schema
    private String phoneNumber;
    /**
     * email
     */
    @Schema
    private String email;
    /**
     * dateOfBirth
     */
    @Schema
    private LocalDate dateOfBirth;
    /**
     * gender
     */
    @Schema
    private String gender;
    /**
     * clientType
     */
    @Schema
    private String customerType;

    /**
     * staffId
     */
    @Schema
    private Integer staffId;
    /**
     * staffName
     */
    @Schema
    private String staffName;
    /**
     * countryIsoCode
     */
    @Schema
    private String countryIsoCode;
    /**
     * originChannel
     */
    @Schema
    private String originChannel;

}
