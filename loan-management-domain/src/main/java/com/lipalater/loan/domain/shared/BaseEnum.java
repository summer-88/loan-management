package com.lipalater.loan.domain.shared;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.domain.exception.BizException;
import java.util.Arrays;
import java.util.stream.Collectors;

public class BaseEnum {

  private BaseEnum() {
  }

  public static <T extends Enum<T>> T getEnumFromString(Class<T> enumClass, String value) {
    if (CharSequenceUtil.isBlank(value)) {
      return null;
    }

    String enumValue = value.trim().toUpperCase().replace(" ", "_");

    return Arrays.stream(enumClass.getEnumConstants())
        .filter(e -> e.name().equalsIgnoreCase(enumValue))
        .findFirst()
        .orElseThrow(() -> new BizException(
            "Invalid value: " + value + " for " + enumClass.getName()));
  }

  public static <T extends Enum<T>> String getStringFromEnum(T t) {
    if (t == null) {
      return null;
    }

    return Arrays.asList(t.toString().toLowerCase().split("_")).stream()
        .map(CharSequenceUtil::upperFirst).collect(Collectors.joining(" "));
  }
}
