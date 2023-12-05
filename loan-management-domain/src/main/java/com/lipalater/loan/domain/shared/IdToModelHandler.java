package com.lipalater.loan.domain.shared;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.exception.BizException;
import java.lang.reflect.InvocationTargetException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class IdToModelHandler {

  private IdToModelHandler() {
  }

  public static <T extends BaseModel> T handle(Class<T> modelClass, Long id) {
    if (id == null) {
      return null;
    }

    try {
      T model = modelClass.getDeclaredConstructor().newInstance();
      model.setId(id);
      return model;
    } catch (InstantiationException | IllegalAccessException | NoSuchMethodException |
             InvocationTargetException e) {
      throw new BizException("error init model");
    }
  }
}
