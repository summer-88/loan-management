package com.lipalater.loan.domain.shared;

import com.lipalater.loan.domain.common.model.BaseTimeModel;

public class IdToModelHandler {

    public static <T extends BaseTimeModel> T handle(T model, Integer id) {
        if (id == null) {
            return null;
        }

        model.setId(id);

        return model;
    }
}
