package com.lipalater.loan.domain.shared;

import com.lipalater.loan.domain.common.model.BaseTimeModel;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.InvocationTargetException;

@Slf4j
public class IdToModelHandler {

    private IdToModelHandler() {
    }

    public static <T extends BaseTimeModel> T handle(Class<T> modelClass, Integer id) {
        if (id == null) {
            return null;
        }

        try {
            T model = modelClass.getDeclaredConstructor().newInstance();
            model.setId(id);
            return model;
        } catch (InstantiationException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            log.error("Error instantiating model", e);
            return null;
        }
    }
}
