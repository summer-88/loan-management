package com.lipalater.loan.migration.callback.core;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface DtoCallback {
    String entity();
}
