package com.lipalater.loan.app.loan.service;

import com.lipalater.loan.api.loan.ProductGroupService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.loan.executor.ProductGroupQueryExecutor;
import com.lipalater.loan.app.loan.group.command.CreateProductGroupCommand;
import com.lipalater.loan.app.loan.group.command.DeleteProductGroupCommand;
import com.lipalater.loan.app.loan.group.command.UpdateProductGroupCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.product.group.PostProductGroupRequest;
import com.lipalater.loan.dto.product.group.ProductGroupDTO;
import com.lipalater.loan.dto.product.group.ProductGroupListQry;
import com.lipalater.loan.dto.product.group.PutProductGroupRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.loan.mapper.ProductGroupMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ProductGroupServiceImpl implements ProductGroupService {

  private final ProductGroupMapper productGroupMapper;

  private final ProductGroupQueryExecutor productGroupQueryExecutor;

  private final SynchronousCommandProcessingService<CreateProductGroupCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateProductGroupCommand, Result> update;

  private final SynchronousCommandProcessingService<DeleteProductGroupCommand, Result> delete;

  @Override
  public SingleResponse<Result> createProductGroup(
      PostProductGroupRequest postProductGroupRequest) {
    return create.processAndLogCommand(
        new CreateProductGroupCommand(postProductGroupRequest));
  }

  @Override
  public SingleResponse<Result> updateProductGroup(Long id,
      PutProductGroupRequest putProductGroupRequest) {
    return update.processAndLogCommand(
        new UpdateProductGroupCommand(id, putProductGroupRequest));
  }

  @Override
  public SingleResponse<ProductGroupDTO> findProductGroupById(Long id) {
    return SingleResponse.of(productGroupMapper.toDTO(productGroupQueryExecutor.execute(id)));
  }

  @Override
  public MultiResponse<ProductGroupDTO> list(ProductGroupListQry productGroupListQry) {
    return MultiResponse.of(
        productGroupMapper.toDTOList(productGroupQueryExecutor.list(productGroupListQry)));
  }

  @Override
  public SingleResponse<Result> delete(Long id) {
    return delete.processAndLogCommand(
        new DeleteProductGroupCommand(id));
  }
}
