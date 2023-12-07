package com.lipalater.loan.api.customer;

import com.lipalater.loan.dto.customer.blacklist.CustomerBlacklistDTO;
import com.lipalater.loan.dto.customer.blacklist.CustomerBlacklistSaveCmd;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface CustomerBlacklistService {

  SingleResponse<Result> saveBlacklist(CustomerBlacklistSaveCmd customerBlacklistSaveCmd);

  SingleResponse<CustomerBlacklistDTO> findBlacklistById(Long id);

  PageResponse<CustomerBlacklistDTO> page(PageQuery pageQuery);

  SingleResponse<Result> delete(Long id);
}
