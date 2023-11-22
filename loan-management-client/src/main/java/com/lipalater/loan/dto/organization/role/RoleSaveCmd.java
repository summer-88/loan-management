package com.lipalater.loan.dto.organization.role;

import com.lipalater.loan.dto.shared.Command;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RoleSaveCmd extends Command {

    private Integer id;

    @NotBlank
    private String name;

    @NotBlank
    private String description;
}
