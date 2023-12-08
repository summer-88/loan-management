package com.lipalater.loan.app.authentication;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {

  private static final Logger LOG = LoggerFactory.getLogger(SecurityUtils.class);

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
      LOG.debug("no authentication in security context found");
      return Optional.empty();
    }
    String username = customUser.getUsername();
    LOG.debug("found username '{}' in security context", username);

    return Optional.ofNullable(username);
  }

  public static CustomUser getCurrentUser() {
    final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    if (authentication == null) {
      LOG.debug("no authentication in security context found");
      return null;
    }

    Object principal = authentication.getPrincipal();
    if (principal instanceof CustomUser customUser) {
      LOG.debug("found customUser '{}' in security context", customUser);
      return customUser;
    }
    return null;
  }

  public static RequestDetail getRequestDetail() {
    final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    if (authentication == null) {
      LOG.debug("no authentication in security context found");
      return null;
    }

    Object details = authentication.getDetails();
    if (details instanceof RequestDetail requestDetail) {
      LOG.debug("found requestDetail '{}' in security context", requestDetail);
      return requestDetail;
    }
    return null;
  }

}
