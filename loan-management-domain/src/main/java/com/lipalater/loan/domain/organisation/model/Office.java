package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

@Data
public class Office extends BaseModel implements Entity<Office,Integer>,Serializable {
    @Serial
    private static final long serialVersionUID = -1406732384782892638L;

    private Integer id;

    private String name;

    private String nameDecorated;

    private LocalDate openingDate;

    private String hierarchy;

    private Integer parentId;

    private String parentName;

    @Override
    public Integer id() {
        return id;
    }

    public boolean isActivated() {
        return openingDate.isBefore(LocalDate.now());
    }

}
