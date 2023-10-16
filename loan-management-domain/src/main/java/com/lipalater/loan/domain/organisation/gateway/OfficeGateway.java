package com.lipalater.loan.domain.organisation.gateway;

import com.lipalater.loan.domain.organisation.model.Office;

public interface OfficeGateway {
    Office getById(Integer officeId);

}
