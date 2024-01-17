package com.lipalater.loan.migration.util;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class StringUtil {

    public static String list2dateStr(List<Integer> date) {
        return date.stream().map(Object::toString).collect(Collectors.joining("-"));
    }

    public static LocalDate list2localdater(List<Integer> date) {
        return LocalDate.of(date.get(0), date.get(1), date.get(2));
    }
}
