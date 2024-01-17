package com.lipalater.loan.migration.util;

import java.util.List;
import java.util.stream.Collectors;

public class StringUtil {

    public static String list2dateStr(List<Integer> date) {
        return date.stream().map(Object::toString).collect(Collectors.joining("-"));
    }
}
