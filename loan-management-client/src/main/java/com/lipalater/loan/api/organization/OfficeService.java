package com.lipalater.loan.api.organization;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.office.OfficeDTO;
import com.lipalater.loan.dto.organization.office.OfficeListQry;
import com.lipalater.loan.dto.organization.office.OfficeSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface OfficeService {

  SingleResponse<Result> saveOffice(OfficeSaveCmd officeSaveCmd);

  SingleResponse<OfficeDTO> findOfficeById(Integer id);

  PageResponse<OfficeDTO> page(OfficeListQry officeListQry);

  MultiResponse<OfficeDTO> list();
}
