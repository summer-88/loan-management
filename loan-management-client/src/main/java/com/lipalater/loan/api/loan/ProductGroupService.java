package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.group.PostProductGroupRequest;
import com.lipalater.loan.dto.loan.group.ProductGroupDTO;
import com.lipalater.loan.dto.loan.group.ProductGroupListQry;
import com.lipalater.loan.dto.loan.group.PutProductGroupRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface ProductGroupService {

  SingleResponse<Result> createProductGroup(PostProductGroupRequest postProductGroupRequest);

  SingleResponse<Result> updateProductGroup(Long id, PutProductGroupRequest putProductGroupRequest);

  SingleResponse<ProductGroupDTO> findProductGroupById(Long id);

  MultiResponse<ProductGroupDTO> list(ProductGroupListQry productGroupListQry);

  SingleResponse<Result> delete(Long id);
}
