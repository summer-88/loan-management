package com.lipalater.loan.web;

import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.domain.common.cache.CacheUser;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.organisation.mapper.UserMapper;
import com.lipalater.loan.security.jwt.JWTFilter;
import com.lipalater.loan.security.jwt.TokenProvider;
import com.lipalater.loan.security.rest.dto.LoginDto;
import com.lipalater.loan.vo.LoginVo;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.annotation.Resource;
import java.util.stream.Collectors;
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
  private CacheUser cacheUser;

  @Resource
  private UserMapper userMapper;

  public AuthenticationRestController(TokenProvider tokenProvider,
      AuthenticationManagerBuilder authenticationManagerBuilder) {
    this.tokenProvider = tokenProvider;
    this.authenticationManagerBuilder = authenticationManagerBuilder;
  }

  @ApiVersion("1")
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping("/authenticate")
  public ResponseEntity<SingleResponse<LoginVo>> authorize(@RequestBody LoginDto loginDto) {

    UsernamePasswordAuthenticationToken authenticationToken =
        UsernamePasswordAuthenticationToken.unauthenticated(loginDto.getUsername(),
            loginDto.getPassword());

    Authentication authentication;
    try {
      authentication = authenticationManagerBuilder.getObject().authenticate(authenticationToken);
    } catch (AuthenticationException e) {
      return switch (e) {
        case UsernameNotFoundException usernameNotFoundException -> new ResponseEntity<>(
            SingleResponse.unAuthorized(usernameNotFoundException.getMessage()),
            HttpStatus.UNAUTHORIZED);
        case BadCredentialsException badCredentialsException ->
            new ResponseEntity<>(SingleResponse.unAuthorized(badCredentialsException.getMessage()),
                HttpStatus.UNAUTHORIZED);
        case LockedException lockedException ->
            new ResponseEntity<>(SingleResponse.unAuthorized(lockedException.getMessage()),
                HttpStatus.UNAUTHORIZED);
        case DisabledException disabledException ->
            new ResponseEntity<>(SingleResponse.unAuthorized(disabledException.getMessage()),
                HttpStatus.UNAUTHORIZED);
        default -> new ResponseEntity<>(SingleResponse.unAuthorized(e.getMessage()),
            HttpStatus.UNAUTHORIZED);
      };
    }
    SecurityContextHolder.getContext().setAuthentication(authentication);

    String jwt = tokenProvider.createToken(authentication, loginDto.isRememberMe());

    HttpHeaders httpHeaders = new HttpHeaders();
    httpHeaders.add(JWTFilter.AUTHORIZATION_HEADER, JWTFilter.BEARER + jwt);

    User user = cacheUser.getUserByEmail(loginDto.getUsername());
    String permissionCodes = user.getRoles().stream()
        .flatMap(role -> role.getPermissions().stream())
        .map(p -> p.getCode()).distinct()
        .collect(Collectors.joining(","));

    return new ResponseEntity<>(
        SingleResponse.of(new LoginVo(userMapper.toDTO(user), jwt, permissionCodes)), httpHeaders,
        HttpStatus.OK);
  }
}
