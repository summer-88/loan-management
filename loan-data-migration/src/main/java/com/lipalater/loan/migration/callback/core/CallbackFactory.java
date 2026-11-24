package com.lipalater.loan.migration.callback.core;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;

@Component
public class CallbackFactory implements BeanPostProcessor {

  private static final Map<String, Callback<?>> callbacks = new ConcurrentHashMap<>();

  @Override
  public Object postProcessAfterInitialization(@NotNull Object bean, @NotNull String beanName)
      throws BeansException {
    DtoCallback dtoCallback = AnnotationUtils.findAnnotation(bean.getClass(), DtoCallback.class);
    if (dtoCallback != null) {
      callbacks.put(dtoCallback.entity(), (Callback<?>) bean);
    }
    return BeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
  }

  /**
   * 回调按实体名注册，泛型信息在运行时已擦除，类型匹配由调用方保证。
   */
  @SuppressWarnings("unchecked")
  public <T> Callback<T> getCallback(String entity) {
    return (Callback<T>) callbacks.get(entity);
  }
}
