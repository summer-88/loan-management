package com.lipalater.loan.migration.callback.core;

import java.util.List;

@FunctionalInterface
public interface Callback<T> {
    void process(List<T> data);

    default void write(List<T> data) {

    }
}
