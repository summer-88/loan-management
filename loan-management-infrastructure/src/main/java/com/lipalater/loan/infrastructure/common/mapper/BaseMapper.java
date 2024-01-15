package com.lipalater.loan.infrastructure.common.mapper;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.shared.DTO;
import jakarta.annotation.Resource;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.IterableMapping;
import org.mapstruct.Named;

@Slf4j
public abstract class BaseMapper<T extends BaseEntity<T>, D extends DTO> {

  @Resource
  private UserIdNameHandler userIdNameHandler;

  @Named("toDTO")
  public abstract D toDTO(T domain);

  @IterableMapping(qualifiedByName = "toDTO")
  public abstract List<D> toDTOList(List<T> domains);

  @Named("userIdToString")
  public String userIdToString(Long id) {
    return userIdNameHandler.getUserName(id);
  }
}
