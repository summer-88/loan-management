package com.lipalater.loan.dto.organization.user;

import com.lipalater.loan.dto.shared.Command;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSaveCmd extends Command {

    private Integer id;

    @Size(max = 255)
    @NotBlank
    private String userName;

    @Size(max = 255)
    @NotBlank
    private String firstName;

    @Size(max = 255)
    @NotBlank
    private String lastName;

    @Size(max = 255)
    @Email
    @NotBlank
    private String email;

    @Size(max = 255)
    private String password;

    @Size(max = 8)
    @NotBlank
    private String callingCode;

    @Size(max = 32)
    @NotBlank
    private String phoneNumber;

    @Min(1)
    @NotNull
    private Integer officeId;

    @NotBlank
    private String status;

    @NotBlank
    private String roleIds;
}
