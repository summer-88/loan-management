package com.lipalater.loan.app;

import io.vavr.control.Either;

public interface Validator<T> {

    Either<Boolean,String> validate(T data);

}
