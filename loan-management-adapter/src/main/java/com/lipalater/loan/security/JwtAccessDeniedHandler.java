package com.lipalater.loan.security;

import static org.springframework.http.HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN;
import static org.springframework.http.HttpHeaders.CACHE_CONTROL;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import cn.hutool.json.JSONUtil;
import com.lipalater.loan.dto.shared.Response;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class JwtAccessDeniedHandler implements AccessDeniedHandler {

  @Override
  public void handle(HttpServletRequest request, HttpServletResponse response,
      AccessDeniedException accessDeniedException) throws IOException {
    // This is invoked when user tries to access a secured REST resource without the necessary authorization
    // We should just send a 403 Forbidden response because there is no 'error' page to redirect to
    // Here you can place any message you want
    log.error("Responding with forbidden error. Message - {}", accessDeniedException.getMessage());
    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    response.setHeader(ACCESS_CONTROL_ALLOW_ORIGIN, "*");
    response.setHeader(CACHE_CONTROL, "no-cache");
    response.setCharacterEncoding("UTF-8");
    response.setContentType(APPLICATION_JSON_VALUE);
    response.getWriter()
        .println(JSONUtil.parse(Response.forbidden(accessDeniedException.getMessage())));
    response.getWriter().flush();
  }
}
