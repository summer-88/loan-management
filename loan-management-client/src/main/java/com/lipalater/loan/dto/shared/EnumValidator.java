package com.lipalater.loan.dto.shared;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EnumValidator implements ConstraintValidator<ValidEnumValue, String> {

  private List<String> allowedValues;

  @Override
  public void initialize(ValidEnumValue constraintAnnotation) {
    Class<? extends Enum<?>> enumClass = constraintAnnotation.enumClass();
    Enum<?>[] enumConstants = enumClass.getEnumConstants();
    allowedValues = Arrays.stream(enumConstants)
        .map(Enum::name)
        .collect(Collectors.toList());
  }

  @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {
    return value != null && allowedValues.contains(value.toUpperCase());
  }
}
