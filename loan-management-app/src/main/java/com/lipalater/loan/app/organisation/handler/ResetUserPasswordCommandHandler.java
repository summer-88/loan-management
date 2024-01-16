package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.ResetUserPasswordCommand;
import com.lipalater.loan.app.organisation.cache.CacheUser;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.USER, action = ActionName.RESET_PASSWORD)
public class ResetUserPasswordCommandHandler implements
    CommandSourceHandler<ResetUserPasswordCommand, Result> {

  private final UserRepository userRepository;

  private final CacheUser cacheUser;

  @Override
  public SingleResponse<Result> processCommand(ResetUserPasswordCommand command) {
    User user = userRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.USER, command.getId()));
    user.setPassword(command.getPassword());
    cacheUser.evictCacheByEmail(user.getEmail());

    return SingleResponse.of(
        Result.builder().resourceId(user.getId()).build());
  }
}
