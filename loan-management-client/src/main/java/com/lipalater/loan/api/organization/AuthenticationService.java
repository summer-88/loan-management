package com.lipalater.loan.api.organization;

import com.lipalater.loan.dto.organization.user.PostAuthenticationRequest;
import com.lipalater.loan.dto.organization.user.PostAuthenticationResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface AuthenticationService {

  SingleResponse<PostAuthenticationResponse> authenticate(
      PostAuthenticationRequest postAuthenticationRequest);
}
