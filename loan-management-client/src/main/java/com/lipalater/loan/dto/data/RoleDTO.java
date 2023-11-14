package com.lipalater.loan.dto.data;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@ToString
public class RoleDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = -696289976613151926L;

    private Integer id;

    private String name;

    private String description;

    private Integer sort;

    private String status;

}
