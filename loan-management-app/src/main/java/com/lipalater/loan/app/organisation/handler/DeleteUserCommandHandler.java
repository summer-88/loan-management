package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.DeleteUserCommand;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.domain.organisation.repository.UserRoleRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.USER, action = ActionName.DELETE)
public class DeleteUserCommandHandler implements
    CommandSourceHandler<DeleteUserCommand, Result> {

  private final UserRepository userRepository;

  private final UserRoleRepository userRoleRepository;

  @Override
  @Transactional(rollbackFor = Exception.class)
  public SingleResponse<Result> processCommand(DeleteUserCommand command) {
    userRepository.delete(command.getId());
    userRoleRepository.deleteByUserId(command.getId());
    return SingleResponse.of(Result.builder().resourceId(command.getId()).build());
  }
}
