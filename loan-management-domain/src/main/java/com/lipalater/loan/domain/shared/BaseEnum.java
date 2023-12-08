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

  public static String getStringFromEnum(Object t) {
    if (t == null) {
      return null;
    }

    return Arrays.asList(t.toString().toLowerCase().split("_")).stream()
        .map(CharSequenceUtil::upperFirst).collect(Collectors.joining(" "));
  }

  public static String transferString(String str) {
    if (CharSequenceUtil.isBlank(str)) {
      return null;
    }

    return Arrays.stream(str.split(" ")).map(String::toUpperCase).collect(
        Collectors.joining("_"));
  }
}
