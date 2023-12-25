package com.lipalater.loan.infrastructure.common.mapper;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

public interface BasicMapper<D extends BaseModel, E extends BaseEntity> {

  @Named("toDomain")
  D toDomain(E entity);

  @IterableMapping(qualifiedByName = "toDomain")
  List<D> toDomainList(List<E> entities);

  @Named("toEntity")
  E toEntity(D domain);

  @IterableMapping(qualifiedByName = "toEntity")
  List<E> toEntityList(List<D> domains);

  @Named("updateDomain")
  void updateDomain(E entity, @MappingTarget D domain);

  @Named("updateEntity")
  void updateEntity(D domain, @MappingTarget E entity);

}
