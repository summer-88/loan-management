package com.lipalater.loan.config;

import com.lipalater.loan.app.authentication.TokenProvider;
import com.lipalater.loan.domain.organisation.repository.PermissionRepository;
import com.lipalater.loan.security.JWTFilter;
import com.lipalater.loan.security.JwtAccessDeniedHandler;
import com.lipalater.loan.security.JwtAuthenticationEntryPoint;
import jakarta.annotation.Resource;
import java.util.Arrays;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.annotation.web.configurers.FormLoginConfigurer;
import org.springframework.security.config.annotation.web.configurers.HttpBasicConfigurer;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class WebSecurityConfig {

  private final TokenProvider tokenProvider;
  private final JwtAuthenticationEntryPoint authenticationErrorHandler;
  private final JwtAccessDeniedHandler jwtAccessDeniedHandler;
  @Resource
  private PermissionRepository permissionRepository;

  public WebSecurityConfig(
      TokenProvider tokenProvider,
      JwtAuthenticationEntryPoint authenticationErrorHandler,
      JwtAccessDeniedHandler jwtAccessDeniedHandler
  ) {
    this.tokenProvider = tokenProvider;
    this.authenticationErrorHandler = authenticationErrorHandler;
    this.jwtAccessDeniedHandler = jwtAccessDeniedHandler;
  }

  // Configure BCrypt password encoder =====================================================================
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  // Configure paths and requests that should be ignored by Spring Security ================================

  @Bean
  public WebSecurityCustomizer webSecurityCustomizer() {
    return web -> web.ignoring()
        // Spring Security should completely ignore URLs starting with /resources/
        .requestMatchers("/v3/api-docs/**")
        .requestMatchers("/swagger-ui/**")
        .requestMatchers("/doc.html")
        .requestMatchers("/webjars/**")
        .requestMatchers("/favicon.ico");
  }

  @Bean
  public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
    http
        // Disable basic plaintext authentication
        .httpBasic(HttpBasicConfigurer::disable)
        .cors(c -> c.configurationSource(request -> {
          CorsConfiguration cors = new CorsConfiguration();
          cors.setAllowedOrigins(List.of("*"));
          cors.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
          cors.setAllowedHeaders(List.of("*"));
          return cors;
        }))
        // Separate front-end and back-end architecture without csrf protection
        .csrf(CsrfConfigurer::disable)
        // Disable default login page
        .formLogin(FormLoginConfigurer::disable)
        // Disable default logout page
        .logout(LogoutConfigurer::disable)
        // Set the EntryPoint of the exception, if not set, the default use Http403ForbiddenEntryPoint
        .exceptionHandling(exceptionHandling -> exceptionHandling
            .authenticationEntryPoint(authenticationErrorHandler)
            .accessDeniedHandler(jwtAccessDeniedHandler))
        // The front-end and back-end separation is stateless, no need for session anymore, just disable it.
        .sessionManagement(
            session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(authorizeHttpRequests -> {
          authorizeHttpRequests
              // Allow all OPTIONS requests
              .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
              // Allow direct access to authorised login interfaces
              .requestMatchers(HttpMethod.POST, "/v1/authenticate").permitAll()
              .requestMatchers(HttpMethod.POST, "/v1/user/sendEmailOTP").permitAll()
              .requestMatchers(HttpMethod.POST, "/v1/user/checkEmailOTP").permitAll()
              .requestMatchers(HttpMethod.PUT, "/v1/user/changePassword").permitAll()
              // Allow anonymous access to the SpringMVC default error address
              .requestMatchers("/error").permitAll();

          permissionRepository.findAll().forEach(
              permission -> authorizeHttpRequests.requestMatchers(
                  HttpMethod.valueOf(permission.getType().name()),
                  permission.getUrl()).hasAuthority("ROLE_" + permission.getCode()));

          // Allow arbitrary requests to be accessed by logged-in users without checking Authority
          authorizeHttpRequests.anyRequest().authenticated();
        })
        .addFilterBefore(new JWTFilter(tokenProvider), UsernamePasswordAuthenticationFilter.class);

    return http.build();
  }
}
