package com.lipalater.loan.migration.callback.core;

import org.jetbrains.annotations.NotNull;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@SuppressWarnings("all")
@Component
public class CallbackFactory implements BeanPostProcessor {

    private static final Map<String, Callback<?>> callbacks = new ConcurrentHashMap<>();

    @Override
    public Object postProcessAfterInitialization(@NotNull Object bean, @NotNull String beanName) throws BeansException {
        DtoCallback dtoCallback = AnnotationUtils.findAnnotation(bean.getClass(), DtoCallback.class);
        if (dtoCallback != null) {
            callbacks.put(dtoCallback.entity(), ( Callback<?> ) bean);
        }
        return BeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
    }

    public <T> Callback<T> getCallback(String entity) {
        return ( Callback<T> ) callbacks.get(entity);
    }
}
