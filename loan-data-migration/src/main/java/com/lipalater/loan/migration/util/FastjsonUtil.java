package com.lipalater.loan.migration.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;

import java.util.List;

public class FastjsonUtil {

    private static <T> TypeReference<List<T>> listType(Class<T> type) {
        return new TypeReference<List<T>>(type) {
        };
    }

    public static <T> List<T> getList(String json, Class<T> elemClass) {
        return json2bean(json, listType(elemClass));
    }

    public static <T> T json2bean(String json, TypeReference<T> type) {
        return JSON.parseObject(json, type);
    }

    public static <T> T json2bean(String json, Class<T> type) {
        return JSON.parseObject(json, type);
    }

    public static String bean2json(Object data) {
        return JSON.toJSONString(data);
    }
}
