package com.lipalater.loan.app.validator;

public interface Validator<T> {

  ValidationResult validate(T data);

}
