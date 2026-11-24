package com.lipalater.loan.app.authentication;

import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Slf4j
public class SecurityUtils {

  private SecurityUtils() {
    throw new IllegalStateException("Utility class");
  }

  /**
   * Get the login of the current user.
   *
   * @return the login of the current user.
   */
  public static Optional<String> getCurrentUsername() {
    final CustomUser customUser = getCurrentUser();

    if (customUser == null) {
      log.debug("no authentication in security context found");
      return Optional.empty();
    }
    String username = customUser.getUsername();
    log.debug("found username '{}' in security context", username);

    return Optional.ofNullable(username);
  }

  public static CustomUser getCurrentUser() {
    final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    if (authentication == null) {
      log.debug("no authentication in security context found");
      return null;
    }

    Object principal = authentication.getPrincipal();
    if (principal instanceof CustomUser customUser) {
      log.debug("found customUser '{}' in security context", customUser);
      return customUser;
    }
    return null;
  }

  public static RequestDetail getRequestDetail() {
    final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    if (authentication == null) {
      log.debug("no authentication in security context found");
      return null;
    }

    Object details = authentication.getDetails();
    if (details instanceof RequestDetail requestDetail) {
      log.debug("found requestDetail '{}' in security context", requestDetail);
      return requestDetail;
    }
    return null;
  }

}
