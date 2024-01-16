package com.lipalater.loan.app.authentication;


import com.lipalater.loan.app.organisation.cache.CacheUser;
import com.lipalater.loan.domain.organisation.repository.PermissionRepository;
import com.lipalater.loan.dto.organization.user.data.UserData;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;
import javax.crypto.SecretKey;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.security.authentication.AccountExpiredException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TokenProvider implements InitializingBean {

  private final String base64Secret;
  private final long tokenValidityInMilliseconds;
  private final long tokenValidityInMillisecondsForRememberMe;

  private SecretKey key;

  @Resource
  private CacheUser cacheUser;

  @Resource
  private PermissionRepository permissionRepository;

  public TokenProvider(JWTProperties jwtProperties) {
    this.base64Secret = jwtProperties.getBase64Secret();
    this.tokenValidityInMilliseconds = jwtProperties.getTokenValidityInSeconds() * 1000;
    this.tokenValidityInMillisecondsForRememberMe =
        jwtProperties.getTokenValidityInSecondsForRememberMe() * 1000;
  }

  @Override
  public void afterPropertiesSet() {
    byte[] keyBytes = Decoders.BASE64.decode(base64Secret);
    this.key = Keys.hmacShaKeyFor(keyBytes);
  }

  public String createToken(Authentication authentication, boolean rememberMe) {
    long now = System.currentTimeMillis();
    Date validity = new Date(now + (rememberMe ? this.tokenValidityInMillisecondsForRememberMe
        : this.tokenValidityInMilliseconds));

    Object object = authentication.getPrincipal();
    if (object instanceof CustomUser customUser) {
      return Jwts.builder().subject(customUser.getEmail()).signWith(key, Jwts.SIG.HS512)
          .expiration(validity).compact();
    } else {
      throw new BadCredentialsException("wrong principal type");
    }
  }

  public UsernamePasswordAuthenticationToken getAuthentication(String token) {
    Claims claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();

    UserData user = cacheUser.getUserByEmail(claims.getSubject());
    if (user == null) {
      throw new UsernameNotFoundException("user does not exist");
    }
    if (!user.isEnabled()) {
      throw new LockedException("user is not enabled");
    }
    if (!user.isAccountNonLocked()) {
      throw new AccountExpiredException("user account is locked");
    }
    Set<String> codeSet;
    if (user.getUserName().equals("admin")) {
      codeSet = permissionRepository.findAll().stream().map(p -> "ROLE_" + p.getCode())
          .collect(Collectors.toSet());
    } else {
      codeSet = user.permissions();
    }

    Collection<? extends GrantedAuthority> authorities = codeSet.stream()
        .map(SimpleGrantedAuthority::new).toList();

    CustomUser principal = new CustomUser(user);
    return new UsernamePasswordAuthenticationToken(principal, token, authorities);
  }

  public boolean validateToken(String authToken) {
    try {
      Jwts.parser().verifyWith(key).build().parseSignedClaims(authToken);
      return true;
    } catch (io.jsonwebtoken.security.SecurityException | MalformedJwtException e) {
      log.info("Invalid JWT signature.");
      log.trace("Invalid JWT signature trace:", e);
    } catch (ExpiredJwtException e) {
      log.info("Expired JWT token.");
      log.trace("Expired JWT token trace:", e);
    } catch (UnsupportedJwtException e) {
      log.info("Unsupported JWT token.");
      log.trace("Unsupported JWT token trace:", e);
    } catch (IllegalArgumentException e) {
      log.info("JWT token compact of handler are invalid.");
      log.trace("JWT token compact of handler are invalid trace:", e);
    }

    return false;
  }
}
