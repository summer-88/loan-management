package com.lipalater.loan.config;

import com.lipalater.loan.security.JwtAccessDeniedHandler;
import com.lipalater.loan.security.JwtAuthenticationEntryPoint;
import com.lipalater.loan.security.jwt.JWTFilter;
import com.lipalater.loan.security.jwt.TokenProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.annotation.web.configurers.FormLoginConfigurer;
import org.springframework.security.config.annotation.web.configurers.HttpBasicConfigurer;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.CorsFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class WebSecurityConfig {

   private final TokenProvider tokenProvider;
   private final CorsFilter corsFilter;
   private final JwtAuthenticationEntryPoint authenticationErrorHandler;
   private final JwtAccessDeniedHandler jwtAccessDeniedHandler;

   private final JWTFilter jwtFilter;

   public WebSecurityConfig(
      TokenProvider tokenProvider,
      CorsFilter corsFilter,
      JwtAuthenticationEntryPoint authenticationErrorHandler,
      JwtAccessDeniedHandler jwtAccessDeniedHandler
   ) {
      this.tokenProvider = tokenProvider;
      this.corsFilter = corsFilter;
      this.authenticationErrorHandler = authenticationErrorHandler;
      this.jwtAccessDeniedHandler = jwtAccessDeniedHandler;
      this.jwtFilter = new JWTFilter(tokenProvider);
   }

   // Configure BCrypt password encoder =====================================================================

   @Bean
   public PasswordEncoder passwordEncoder() {
      return new BCryptPasswordEncoder();
   }

   // Configure paths and requests that should be ignored by Spring Security ================================

   @Bean
   public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
      http
              // 禁用basic明文验证
              .httpBasic(HttpBasicConfigurer::disable)
              // 前后端分离架构不需要csrf保护
              .csrf(CsrfConfigurer::disable)
              // 禁用默认登录页
              .formLogin(FormLoginConfigurer::disable)
              // 禁用默认登出页
              .logout(LogoutConfigurer::disable)
              // 设置异常的EntryPoint，如果不设置，默认使用Http403ForbiddenEntryPoint
              .exceptionHandling(exceptionHandling -> exceptionHandling
                      .authenticationEntryPoint(authenticationErrorHandler)
                      .accessDeniedHandler(jwtAccessDeniedHandler))
              // 前后端分离是无状态的，不需要session了，直接禁用。
              .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
              .authorizeHttpRequests(authorizeHttpRequests -> authorizeHttpRequests
                      // 允许所有OPTIONS请求
                      .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                      // 允许直接访问授权登录接口
                      .requestMatchers(HttpMethod.POST, "/v1/authenticate").permitAll()
                      // 允许 SpringMVC 的默认错误地址匿名访问
                      .requestMatchers("/error").permitAll()
                      // 其他所有接口必须有Authority信息，Authority在登录成功后的UserDetailsImpl对象中默认设置“ROLE_USER”
                      //.requestMatchers("/**").hasAnyAuthority("ROLE_USER")
                      .requestMatchers("/api/person").hasAuthority("ROLE_USER")
                      .requestMatchers("/api/admin").hasAuthority("ROLE_ADMIN")
                      // 允许任意请求被已登录用户访问，不检查Authority
                      .anyRequest().authenticated())
              .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

      return http.build();
   }
}
