package com.lipalater.loan.web;

import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.domain.common.constant.CacheKey;
import com.lipalater.loan.domain.util.RedisCacheUtil;
import com.lipalater.loan.dto.shared.Response;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.security.CustomUser;
import com.lipalater.loan.security.jwt.JWTFilter;
import com.lipalater.loan.security.jwt.TokenProvider;
import com.lipalater.loan.security.rest.dto.LoginDto;
import com.lipalater.loan.vo.LoginVo;
import jakarta.annotation.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller to authenticate users.
 */
@RestController
public class AuthenticationRestController {

  private final TokenProvider tokenProvider;

  private final AuthenticationManagerBuilder authenticationManagerBuilder;

  @Resource
  RedisCacheUtil redisCacheUtil;

  public AuthenticationRestController(TokenProvider tokenProvider,
      AuthenticationManagerBuilder authenticationManagerBuilder) {
    this.tokenProvider = tokenProvider;
    this.authenticationManagerBuilder = authenticationManagerBuilder;
  }

  @ApiVersion("1")
  @PostMapping("/authenticate")
  public ResponseEntity<Response> authorize(@RequestBody LoginDto loginDto) {

    UsernamePasswordAuthenticationToken authenticationToken =
        UsernamePasswordAuthenticationToken.unauthenticated(loginDto.getUsername(),
            loginDto.getPassword());

    Authentication authentication;
    try {
      authentication = authenticationManagerBuilder.getObject().authenticate(authenticationToken);
    } catch (AuthenticationException e) {
      return switch (e) {
        case UsernameNotFoundException usernameNotFoundException ->
            new ResponseEntity<>(Response.unauthorized(usernameNotFoundException.getMessage()),
                HttpStatus.UNAUTHORIZED);
        case BadCredentialsException badCredentialsException ->
            new ResponseEntity<>(Response.unauthorized(badCredentialsException.getMessage()),
                HttpStatus.UNAUTHORIZED);
        case LockedException lockedException ->
            new ResponseEntity<>(Response.unauthorized(lockedException.getMessage()),
                HttpStatus.UNAUTHORIZED);
        case DisabledException disabledException ->
            new ResponseEntity<>(Response.unauthorized(disabledException.getMessage()),
                HttpStatus.UNAUTHORIZED);
        default ->
            new ResponseEntity<>(Response.unauthorized(e.getMessage()), HttpStatus.UNAUTHORIZED);
      };
    }
    SecurityContextHolder.getContext().setAuthentication(authentication);

    Object object = authentication.getPrincipal();
    if (object instanceof CustomUser customUser) {
      redisCacheUtil.set(CacheKey.LOGIN + customUser.getId(), customUser.getUsername());
    }

    String jwt = tokenProvider.createToken(authentication, loginDto.isRememberMe());

    HttpHeaders httpHeaders = new HttpHeaders();
    httpHeaders.add(JWTFilter.AUTHORIZATION_HEADER, JWTFilter.BEARER + jwt);

    return new ResponseEntity<>(SingleResponse.of(new LoginVo(jwt)), httpHeaders, HttpStatus.OK);
  }

}
