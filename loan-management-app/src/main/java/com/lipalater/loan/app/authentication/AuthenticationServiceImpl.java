package com.lipalater.loan.app.authentication;

import com.lipalater.loan.api.organization.AuthenticationService;
import com.lipalater.loan.app.organisation.cache.CacheUser;
import com.lipalater.loan.dto.organization.permission.data.PermissionData;
import com.lipalater.loan.dto.organization.user.PostAuthenticationRequest;
import com.lipalater.loan.dto.organization.user.PostAuthenticationResponse;
import com.lipalater.loan.dto.organization.user.data.UserData;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.UserMapper;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

  private final AuthenticationManagerBuilder authenticationManagerBuilder;

  private final TokenProvider tokenProvider;

  private final CacheUser cacheUser;

  private final UserMapper userMapper;

  @Override
  @Transactional
  public SingleResponse<PostAuthenticationResponse> authenticate(
      PostAuthenticationRequest postAuthenticationRequest) {
    UsernamePasswordAuthenticationToken authenticationToken =
        UsernamePasswordAuthenticationToken.unauthenticated(postAuthenticationRequest.getEmail(),
            postAuthenticationRequest.getPassword());

    Authentication authentication = authenticationManagerBuilder.getObject()
        .authenticate(authenticationToken);

    SecurityContextHolder.getContext().setAuthentication(authentication);

    String jwt = tokenProvider.createToken(authentication,
        postAuthenticationRequest.isRememberMe());

    UserData user = cacheUser.getUserByEmail(postAuthenticationRequest.getEmail());
    String permissionCodes = user.getRoles().stream()
        .flatMap(role -> role.getPermissions().stream())
        .map(PermissionData::getCode).distinct()
        .collect(Collectors.joining(","));
    return SingleResponse.of(
        new PostAuthenticationResponse(userMapper.toDTO(user), jwt, permissionCodes));
  }
}
