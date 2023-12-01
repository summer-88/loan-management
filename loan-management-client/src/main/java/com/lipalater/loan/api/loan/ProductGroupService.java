package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.group.ProductGroupDTO;
import com.lipalater.loan.dto.loan.group.ProductGroupListQry;
import com.lipalater.loan.dto.loan.group.ProductGroupSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface ProductGroupService {
  SingleResponse<Result> saveProductGroup(ProductGroupSaveCmd productGroupSaveCmd);

  SingleResponse<ProductGroupDTO> findProductGroupById(Integer id);

  MultiResponse<ProductGroupDTO> list(ProductGroupListQry productGroupListQry);

  SingleResponse<Result> delete(Integer id);
}
