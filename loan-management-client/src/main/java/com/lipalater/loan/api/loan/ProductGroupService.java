package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.ProductGroupDTO;
import com.lipalater.loan.dto.loan.ProductGroupSaveCmd;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface ProductGroupService {
  SingleResponse<Result> saveProductGroup(ProductGroupSaveCmd productGroupSaveCmd);

  SingleResponse<ProductGroupDTO> findProductGroupById(Integer id);
}
