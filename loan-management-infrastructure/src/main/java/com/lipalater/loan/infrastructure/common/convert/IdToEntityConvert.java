package com.lipalater.loan.infrastructure.common.convert;

import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import java.lang.reflect.InvocationTargetException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class IdToEntityConvert {

  private IdToEntityConvert() {
  }

  public static <T extends BaseEntity> T handle(Class<T> entityClass, Long id) {
    if (id == null) {
      return null;
    }

    try {
      T entity = entityClass.getDeclaredConstructor().newInstance();
      entity.setId(id);
      return entity;
    } catch (InstantiationException | IllegalAccessException | NoSuchMethodException |
             InvocationTargetException e) {
      throw new BizException("error init entity");
    }
  }
}
