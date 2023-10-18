package com.lipalater.loan.dto.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;


@Data
public class CustomerDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = -1912358344725580962L;

    /**
     * id
     */
    private Integer id;
    /**
     * accountNo
     */
    private String accountNo;
    /**
     * externalId
     */
    private String externalId;
    /**
     * status
     */
    private String status;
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
     * clientType
     */
    private String customerType;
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
     * countryIsoCode
     */
    private String countryIsoCode;
    /**
     * originChannel
     */
    private String originChannel;

}
