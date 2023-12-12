package com.lipalater.loan.security;

import com.google.common.collect.Lists;
import com.lipalater.loan.app.authentication.RequestDetail;
import com.lipalater.loan.app.authentication.TokenProvider;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Filters incoming requests and installs a Spring Security principal if a header corresponding to a
 * valid user is found.
 */
@Slf4j
public class JWTFilter extends OncePerRequestFilter {

  public static final String AUTHORIZATION_HEADER = "Authorization";

  public static final String BEARER = "Bearer ";

  private final TokenProvider tokenProvider;

  public JWTFilter(TokenProvider tokenProvider) {
    this.tokenProvider = tokenProvider;
  }

  @Override
  protected void doFilterInternal(@NonNull HttpServletRequest servletRequest,
      @NonNull HttpServletResponse servletResponse, @NonNull FilterChain filterChain)
      throws ServletException, IOException {
    if (!isPathToExclude(servletRequest.getRequestURI())) {
      String jwt = resolveToken(servletRequest);
      String requestURI = servletRequest.getRequestURI();
      String remoteAddr = servletRequest.getRemoteAddr();
      String servletPath = servletRequest.getServletPath();
      if (StringUtils.hasText(jwt) && tokenProvider.validateToken(jwt)) {
        RequestDetail requestDetail = new RequestDetail();
        requestDetail.setRemoteAddr(remoteAddr);
        requestDetail.setServletPath(servletPath);
        UsernamePasswordAuthenticationToken authentication = tokenProvider.getAuthentication(jwt);
        authentication.setDetails(requestDetail);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        log.debug("set Authentication to security context for '{}', uri: {}",
            authentication.getName(), requestURI);
      } else {
        log.debug("no valid JWT token found, uri: {}", requestURI);
      }
    }

    filterChain.doFilter(servletRequest, servletResponse);
  }

  // 指定不需要经过JWT过滤器的URL模式
  private boolean isPathToExclude(String requestURI) {
    String url = requestURI.substring(requestURI.indexOf("/",
        1)); // application.properties中定义了context-path，requestURI开头会带有/lms, 这里要去掉
    AntPathMatcher antPathMatcher = new AntPathMatcher();
    return Lists.newArrayList("/v1/authenticate", "/v1/user/sendEmailOTP", "/v1/user/checkEmailOTP",
            "/v1/user/changePassword").stream()
        .anyMatch(path -> antPathMatcher.match(path, url));
  }

  private String resolveToken(HttpServletRequest request) {
    String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
    if (StringUtils.hasText(bearerToken)) {
      return bearerToken.startsWith(BEARER) ? bearerToken.substring(7) : bearerToken;
    }
    return null;
  }
}
