package com.lipalater.loan.app.loan.group.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.group.command.UpdateProductGroupCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.loan.repository.ProductGroupRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.product.group.PutProductGroupRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.loan.mapper.ProductGroupMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.PRODUCT_GROUP, action = ActionName.UPDATE)
public class UpdateProductGroupCommandHandler implements
    CommandSourceHandler<UpdateProductGroupCommand, Result> {

  private final ProductGroupRepository productGroupRepository;

  private final ProductGroupMapper productGroupMapper;

  @Override
  public SingleResponse<Result> processCommand(UpdateProductGroupCommand command) {
    PutProductGroupRequest putProductGroupRequest = command.getPutProductGroupRequest();

    ProductGroup productGroup = productGroupRepository.findByNameIgnoreCase(
        putProductGroupRequest.getName());

    ProductGroup exist = productGroupRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.PRODUCT_GROUP, command.getId()));
    Assert.isTrue(
        productGroup == null || productGroup.getId().equals(exist.getId()),
        "Product group already exists");

    ProductGroup domain = productGroupMapper.putRequestToDomain(putProductGroupRequest);
    domain.setId(command.getId());

    return SingleResponse.of(Result.builder().resourceId(
            productGroupRepository.save(domain).getId())
        .build());
  }
}
