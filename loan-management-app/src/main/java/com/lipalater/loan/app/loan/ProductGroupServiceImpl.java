package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.loan.ProductGroupService;
import com.lipalater.loan.app.loan.executor.ProductGroupDeleteCmdExe;
import com.lipalater.loan.app.loan.executor.ProductGroupSaveCmdExe;
import com.lipalater.loan.app.loan.executor.query.ProductGroupQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.group.ProductGroupDTO;
import com.lipalater.loan.dto.loan.group.ProductGroupListQry;
import com.lipalater.loan.dto.loan.group.ProductGroupSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.loan.mapper.ProductGroupMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ProductGroupServiceImpl implements ProductGroupService {

  private final ProductGroupSaveCmdExe productGroupSaveCmdExe;

  private final ProductGroupMapper productGroupMapper;

  private final ProductGroupQueryExecutor productGroupQueryExecutor;

  private final ProductGroupDeleteCmdExe productGroupDeleteCmdExe;

  @Override
  public SingleResponse<Result> saveProductGroup(ProductGroupSaveCmd productGroupSaveCmd) {
    return SingleResponse.of(Result.builder()
        .resourceId(productGroupSaveCmdExe.execute(productGroupSaveCmd).getId())
        .build());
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
    return SingleResponse.of(
        Result.builder().resourceId(productGroupDeleteCmdExe.execute(id)).build());
  }
}
