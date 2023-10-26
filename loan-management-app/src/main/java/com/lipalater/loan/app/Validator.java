package com.lipalater.loan.app;

public interface Validator<T> {
    boolean validate(T data);

    String errorMessage();
}
