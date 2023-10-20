package com.lipalater.loan.infrastracture.common.mapper;

import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.shared.DTO;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;

public interface BaseMapper<T extends Entity,D extends DTO,E extends BaseEntity> {

    T toDomain(E entity);

    E toEntity(T domain);

    D toDto(T domain);

}
