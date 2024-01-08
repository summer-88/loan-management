package com.lipalater.loan.api.organization;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.office.OfficeDTO;
import com.lipalater.loan.dto.organization.office.OfficeListQry;
import com.lipalater.loan.dto.organization.office.PostOfficeRequest;
import com.lipalater.loan.dto.organization.office.PutOfficeRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface OfficeService {

  SingleResponse<Result> createOffice(PostOfficeRequest postOfficeRequest);

  SingleResponse<Result> updateOffice(Long id, PutOfficeRequest putOfficeRequest);

  SingleResponse<OfficeDTO> findOfficeById(Long id);

  PageResponse<OfficeDTO> page(OfficeListQry officeListQry);

  MultiResponse<OfficeDTO> list();
}
