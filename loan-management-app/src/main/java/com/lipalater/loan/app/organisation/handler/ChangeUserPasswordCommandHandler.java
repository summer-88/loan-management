package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.cache.CacheUser;
import com.lipalater.loan.app.organisation.command.ChangeUserPasswordCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.user.PutUserChangePasswordRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.USER, action = ActionName.CHANGE_PASSWORD)
public class ChangeUserPasswordCommandHandler implements
    CommandSourceHandler<ChangeUserPasswordCommand, Result> {

  private final UserRepository userRepository;

  private final CacheUser cacheUser;

  @Override
  public SingleResponse<Result> processCommand(ChangeUserPasswordCommand command) {
    PutUserChangePasswordRequest putUserChangePasswordRequest = command.getPutUserChangePasswordRequest();
    Assert.isTrue(putUserChangePasswordRequest.getPassword()
            .equals(putUserChangePasswordRequest.getConfirmPassword()),
        "Two password are inconsistent");
    User user = userRepository.findByEmail(putUserChangePasswordRequest.getEmail())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.USER,
            putUserChangePasswordRequest.getEmail()));
    cacheUser.evictCacheByEmail(putUserChangePasswordRequest.getEmail());
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    user.setPassword(encoder.encode(putUserChangePasswordRequest.getPassword()));
    userRepository.save(user);

    return SingleResponse.of(
        Result.builder().resourceId(user.getId()).build());
  }
}
