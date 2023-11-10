package com.lipalater.loan.security;

import cn.hutool.json.JSONUtil;
import com.lipalater.loan.dto.shared.Response;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtAccessDeniedHandler implements AccessDeniedHandler {

   @Override
   public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException {
      // This is invoked when user tries to access a secured REST resource without the necessary authorization
      // We should just send a 403 Forbidden response because there is no 'error' page to redirect to
      // Here you can place any message you want
      response.setHeader("Access-Control-Allow-Origin", "*");
      response.setHeader("Cache-Control","no-cache");
      response.setCharacterEncoding("UTF-8");
      response.setContentType("application/json");
      response.getWriter().println(JSONUtil.parse(Response.forbidden(accessDeniedException.getMessage())));
      response.getWriter().flush();
   }
}
