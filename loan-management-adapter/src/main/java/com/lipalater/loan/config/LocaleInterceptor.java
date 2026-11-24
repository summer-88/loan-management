package com.lipalater.loan.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Locale;
import org.jspecify.annotations.NonNull;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

public class LocaleInterceptor implements HandlerInterceptor {

  @Override
  public boolean preHandle(HttpServletRequest request, @NonNull HttpServletResponse response,
      @NonNull Object handler) {
    String language = request.getHeader("Accept-Language");
    Locale locale =
        StringUtils.hasText(language) ? Locale.forLanguageTag(language) : Locale.ENGLISH;
    LocaleContextHolder.setLocale(locale);
    return true;
  }
}