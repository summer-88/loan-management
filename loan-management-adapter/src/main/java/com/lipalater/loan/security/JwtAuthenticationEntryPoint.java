package com.lipalater.loan.security;

import cn.hutool.json.JSONUtil;
import com.lipalater.loan.dto.shared.Response;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

   @Override
   public void commence(HttpServletRequest request,
                        HttpServletResponse response,
                        AuthenticationException authException) throws IOException {
      // This is invoked when user tries to access a secured REST resource without supplying any credentials
      // We should just send a 401 Unauthorized response because there is no 'login page' to redirect to
      // Here you can place any message you want
      response.setHeader("Access-Control-Allow-Origin", "*");
      response.setHeader("Cache-Control","no-cache");
      response.setCharacterEncoding("UTF-8");
      response.setContentType("application/json");
      response.getWriter().println(JSONUtil.parse(Response.unauthorized(authException.getMessage())));
      response.getWriter().flush();
   }
}
