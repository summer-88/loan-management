package com.lipalater.loan.dto;

import com.lipalater.loan.dto.shared.Command;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;

@Getter
@Setter
public class UserAddCmd extends Command {

    @Serial
    private static final long serialVersionUID = -3888449045284082197L;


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
    @NotBlank
    private String email;

    @Size(max = 255)
    @NotBlank
    private String password;

    @Min(1)
    @NotNull
    private Integer officeId;

}
