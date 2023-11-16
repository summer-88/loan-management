package com.lipalater.loan.infrastracture.common.mapper;

import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.shared.DTO;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.annotation.Resource;
import org.mapstruct.IterableMapping;
import org.mapstruct.Named;

import java.util.List;

public abstract class BaseMapper<T extends Entity,D extends DTO,E extends BaseEntity> {

    @Resource
    private UserIdNameHandler userIdNameHandler;

    @Named("toDomain")
    public abstract T toDomain(E entity);

    @IterableMapping(qualifiedByName = "toDomain")
    public abstract List<T> toDomainList(List<E> entities);

    @Named("toEntity")
    public abstract E toEntity(T domain);

    @Named("toDTO")
    public abstract D toDTO(T domain);

    @IterableMapping(qualifiedByName = "toDTO")
    public abstract List<D> toDTOList(List<T> domains);

    @Named("userIdToString")
    public String userIdToString(Integer id) {
        return userIdNameHandler.getUserName(id);
    }
}
