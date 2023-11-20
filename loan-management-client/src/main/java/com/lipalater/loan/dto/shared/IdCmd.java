package com.lipalater.loan.dto.shared;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IdCmd extends Command {

    @NotNull
    private Integer id;
}
