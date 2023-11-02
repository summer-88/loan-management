package com.lipalater.loan.app;

import io.vavr.control.Either;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class DataValidator<T> {

    private final T data;

    private final List<Validator<T>> validators = new ArrayList<>();

    @Getter
    private String errorMessage;

    @Getter
    private boolean verified;

    @Getter
    private boolean pass;

    private DataValidator(T data) {
        this.data = data;
    }

    // 添加验证器
    public DataValidator<T> addValidator(Validator<T> validator) {
        validators.add(validator);
        return this;
    }

    // 执行数据验证
    public boolean validateData() {
        if(!isVerified()){
            for (Validator<T> validator : validators) {
                Either<Boolean, String> validated = validator.validate(data);
                if(validated.isRight()){
                    errorMessage = validated.get();
                    return false;
                }
            }
            verified = true;
            pass = true;
            errorMessage = "Validation successful";
            return true;
        }else {
            return pass;
        }
    }

    public static <T> DataValidator<T> forData(T data) {
        return new DataValidator<>(data);
    }

}
