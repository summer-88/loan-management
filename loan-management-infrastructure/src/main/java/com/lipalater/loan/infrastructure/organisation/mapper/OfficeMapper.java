package com.lipalater.loan.infrastructure.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.organization.office.OfficeDTO;
import com.lipalater.loan.dto.organization.office.PostOfficeRequest;
import com.lipalater.loan.dto.organization.office.PutOfficeRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class OfficeMapper extends
    BaseMapper<Office, OfficeDTO> {

  public abstract Office postRequestToDomain(PostOfficeRequest request);

  public abstract Office putRequestToDomain(PutOfficeRequest request);

}
