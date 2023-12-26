package com.lipalater.loan.infrastructure.common.mapper;

import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.DTO;
import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import jakarta.annotation.Resource;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.IterableMapping;
import org.mapstruct.Named;

@Slf4j
public abstract class BaseMapper<T extends Entity, D extends DTO, E extends BaseEntity, C extends Command> {

  @Resource
  private UserIdNameHandler userIdNameHandler;

  @Named("cmdToDomain")
  public abstract T cmdToDomain(C c);

  @Named("toDomain")
  public abstract T toDomain(E entity);

  @IterableMapping(qualifiedByName = "toDomain")
  public abstract List<T> toDomainList(List<E> entities);

  @Named("toEntity")
  public abstract E toEntity(T domain);

  @IterableMapping(qualifiedByName = "toEntity")
  public abstract List<E> toEntityList(List<T> domains);

  @Named("toDTO")
  public abstract D toDTO(T domain);

  @IterableMapping(qualifiedByName = "toDTO")
  public abstract List<D> toDTOList(List<T> domains);

  @Named("userIdToString")
  public String userIdToString(Long id) {
    return userIdNameHandler.getUserName(id);
  }
}
