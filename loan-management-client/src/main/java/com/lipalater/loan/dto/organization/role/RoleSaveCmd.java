package com.lipalater.loan.dto.organization.role;

import com.lipalater.loan.dto.shared.Command;
import lombok.Data;

@Data
public class RoleSaveCmd extends Command {

    private Integer id;

    private String name;

    private String status;
}
