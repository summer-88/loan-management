package com.lipalater.loan.app.authentication;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "jwt")
public class JWTProperties {

  private String base64Secret;
  private long tokenValidityInSeconds;
  private long tokenValidityInSecondsForRememberMe;
}
