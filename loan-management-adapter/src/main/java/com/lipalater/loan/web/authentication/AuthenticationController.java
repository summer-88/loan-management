package com.lipalater.loan.web.authentication;

import com.lipalater.loan.api.organization.AuthenticationService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.organization.user.PostAuthenticationRequest;
import com.lipalater.loan.dto.organization.user.PostAuthenticationResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.security.JWTFilter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller to authenticate users.
 */
@Tag(name = "Authentication", description = "Authentication is the process of verifying the identity of a user. This is done by providing a username and password. If the username and password are correct, the user is authenticated and a token is returned. This token is then used to access the system.")
@RestController
@RequiredArgsConstructor
public class AuthenticationController {

  private final AuthenticationService authenticationService;

  @ApiVersion("1")
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping("/authenticate")
  public ResponseEntity<SingleResponse<PostAuthenticationResponse>> authorize(
      @RequestBody PostAuthenticationRequest postAuthenticationRequest) {

    SingleResponse<PostAuthenticationResponse> authenticate = authenticationService.authenticate(
        postAuthenticationRequest);

    HttpHeaders httpHeaders = new HttpHeaders();
    httpHeaders.add(JWTFilter.AUTHORIZATION_HEADER,
        JWTFilter.BEARER + authenticate.getData().getToken());

    return new ResponseEntity<>(authenticate, httpHeaders, HttpStatus.OK);
  }
}
