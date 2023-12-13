package com.lipalater.loan.app.authentication;

import com.lipalater.loan.api.organization.AuthenticationService;
import com.lipalater.loan.domain.common.cache.CacheUser;
import com.lipalater.loan.domain.organisation.model.Permission;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.organization.user.PostAuthenticationRequest;
import com.lipalater.loan.dto.organization.user.PostAuthenticationResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.organisation.mapper.UserMapper;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

  private final AuthenticationManagerBuilder authenticationManagerBuilder;

  private final TokenProvider tokenProvider;

  private final CacheUser cacheUser;

  private final UserMapper userMapper;

  @Override
  public SingleResponse<PostAuthenticationResponse> authenticate(
      PostAuthenticationRequest postAuthenticationRequest) {
    UsernamePasswordAuthenticationToken authenticationToken =
        UsernamePasswordAuthenticationToken.unauthenticated(postAuthenticationRequest.getUsername(),
            postAuthenticationRequest.getPassword());

    Authentication authentication = authenticationManagerBuilder.getObject()
        .authenticate(authenticationToken);

    SecurityContextHolder.getContext().setAuthentication(authentication);

    String jwt = tokenProvider.createToken(authentication,
        postAuthenticationRequest.isRememberMe());

    cacheUser.evictCacheByEmail(postAuthenticationRequest.getUsername());
    User user = cacheUser.getUserByEmail(postAuthenticationRequest.getUsername());
    String permissionCodes = user.getRoles().stream()
        .flatMap(role -> role.getPermissions().stream())
        .map(Permission::getCode).distinct()
        .collect(Collectors.joining(","));
    return SingleResponse.of(
        new PostAuthenticationResponse(userMapper.toDTO(user), jwt, permissionCodes));
  }
}
