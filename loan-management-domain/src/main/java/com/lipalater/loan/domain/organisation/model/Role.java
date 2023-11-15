package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.enums.CommonStatus;
import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class Role extends BaseModel implements Entity<Role,Integer>, Serializable {

    @Serial
    private static final long serialVersionUID = 3058250821611008858L;

    private Integer id;

    private String name;

    private String description;

    private Integer sort;

    private CommonStatus status;

    @Override
    public Integer id() {
        return id;
    }
}
