package com.lipalater.loan.app.organisation;

import com.lipalater.loan.api.organization.OrganisationService;
import com.lipalater.loan.dto.data.CreateOffice;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class OrganisationServiceImpl implements OrganisationService {

  @Override
  public SingleResponse<Result> createOffice(CreateOffice createOffice) {
    return null;
  }
}
