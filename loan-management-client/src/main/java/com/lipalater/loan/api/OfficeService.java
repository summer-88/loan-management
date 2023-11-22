package com.lipalater.loan.api;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.organization.office.OfficeSaveCmd;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface OfficeService {

  SingleResponse<Result> saveOffice(OfficeSaveCmd officeSaveCmd);
}
