package com.lipalater.loan.app.loan.group.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.group.command.DeleteProductGroupCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.loan.repository.ProductGroupRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.PRODUCT_GROUP, action = ActionName.DELETE)
public class DeleteProductGroupCommandHandler implements
    CommandSourceHandler<DeleteProductGroupCommand, Result> {

  private final ProductGroupRepository productGroupRepository;

  @Override
  public SingleResponse<Result> processCommand(DeleteProductGroupCommand command) {
    Assert.isTrue(!productGroupRepository.existsByParentId(command.getId()),
        "Please delete the children first");
    productGroupRepository.delete(command.getId());
    return SingleResponse.of(Result.builder().resourceId(command.getId()).build());
  }
}
