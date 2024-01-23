package com.lipalater.loan.app.loan.group.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.group.command.CreateProductGroupCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.loan.repository.ProductGroupRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.product.group.PostProductGroupRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.loan.mapper.ProductGroupMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.PRODUCT_GROUP, action = ActionName.CREATE)
public class CreateProductGroupCommandHandler implements
    CommandSourceHandler<CreateProductGroupCommand, Result> {

  private final ProductGroupRepository productGroupRepository;

  private final ProductGroupMapper productGroupMapper;

  @Override
  public SingleResponse<Result> processCommand(CreateProductGroupCommand command) {
    PostProductGroupRequest postProductGroupRequest = command.getPostProductGroupRequest();

    ProductGroup productGroup = productGroupRepository.findByNameIgnoreCase(
        postProductGroupRequest.getName());

    Assert.isTrue(productGroup == null, "Product group already exists");

    return SingleResponse.of(Result.builder().resourceId(
            productGroupRepository.save(productGroupMapper.postRequestToDomain(postProductGroupRequest))
                .getId())
        .build());
  }
}
