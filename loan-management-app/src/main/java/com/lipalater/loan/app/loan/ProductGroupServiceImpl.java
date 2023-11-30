package com.lipalater.loan.app.loan;

import com.lipalater.loan.api.loan.ProductGroupService;
import com.lipalater.loan.app.loan.executor.ProductGroupSaveCmdExe;
import com.lipalater.loan.app.loan.executor.query.ProductGroupQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.ProductGroupDTO;
import com.lipalater.loan.dto.loan.ProductGroupSaveCmd;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.loan.mapper.ProductGroupMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ProductGroupServiceImpl implements ProductGroupService {

  private final ProductGroupSaveCmdExe productGroupSaveCmdExe;

  private final ProductGroupMapper productGroupMapper;

  private final ProductGroupQueryExecutor productGroupQueryExecutor;

  @Override
  public SingleResponse<Result> saveProductGroup(ProductGroupSaveCmd productGroupSaveCmd) {
    return SingleResponse.of(Result.builder()
        .resourceId(productGroupSaveCmdExe.execute(productGroupSaveCmd).getId())
        .build());
  }

  @Override
  public SingleResponse<ProductGroupDTO> findProductGroupById(Integer id) {
    return SingleResponse.of(productGroupMapper.toDTO(productGroupQueryExecutor.execute(id)));
  }
}
