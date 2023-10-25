package com.lipalater.loan.domain.customer.model;


import com.lipalater.loan.domain.customer.enums.CustomerStatus;
import com.lipalater.loan.domain.customer.enums.CustomerType;
import com.lipalater.loan.domain.customer.enums.Gender;
import com.lipalater.loan.domain.customer.enums.OriginChannel;
import com.lipalater.loan.domain.shared.Entity;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

//Domain Entity can choose to extend the domain model which is used for DTO
@Data
public class Customer implements Entity<Customer,Integer>,Serializable {

    @Serial
    private static final long serialVersionUID = 840250984556918009L;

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
    private CustomerStatus status;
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
    private Gender gender;
    /**
     * clientType
     */
    private CustomerType customerType;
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
    private OriginChannel originChannel;


    @Override
    public boolean sameIdentityAs(Customer other) {
        return other != null && id.equals(other.id);
    }

    @Override
    public Integer id() {
        return id;
    }

}
