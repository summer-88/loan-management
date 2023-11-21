package com.lipalater.loan.dto.organization.user;

import com.lipalater.loan.dto.shared.DTO;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serial;

@Data
public class UserDTO extends DTO {
    @Serial
    private static final long serialVersionUID = 21825305344997797L;
    
    private Integer id;

    @Size(max = 255)
    private String userName;

    @Size(max = 255)
    private String firstName;

    @Size(max = 255)
    private String lastName;

    @Size(max = 255)
    private String email;

    @Size(max = 255)
    private String password;

    @Size(max = 8)
    private String callingCode;

    @Size(max = 32)
    private String phoneNumber;

    private String status;

    private Integer officeId;

    private Integer staffId;
}
