package com.lipalater.loan.config;

import com.lipalater.loan.app.authentication.CustomUser;
import java.util.Optional;
import org.jspecify.annotations.NonNull;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

@Configuration
public class UserAuditorBean implements AuditorAware<Long> {

  @NonNull
  @Override
  public Optional<Long> getCurrentAuditor() {
    return Optional.ofNullable(SecurityContextHolder.getContext())
        .map(SecurityContext::getAuthentication)
        .filter(Authentication::isAuthenticated)
        .map(Authentication::getPrincipal)
        .filter(CustomUser.class::isInstance)
        .map(CustomUser.class::cast)
        .map(CustomUser::getId);
  }
}
