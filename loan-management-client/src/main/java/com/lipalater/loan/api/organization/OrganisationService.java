package com.lipalater.loan.api.organization;

import com.lipalater.loan.dto.data.CreateOffice;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface OrganisationService {

  SingleResponse<Result> createOffice(CreateOffice createOffice);

}
