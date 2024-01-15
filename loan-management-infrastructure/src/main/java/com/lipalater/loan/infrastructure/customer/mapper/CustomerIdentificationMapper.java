package com.lipalater.loan.infrastructure.customer.mapper;

import com.lipalater.loan.domain.customer.model.CustomerIdentification;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.customer.identification.CustomerIdentificationDTO;
import com.lipalater.loan.dto.customer.identification.PostCustomerIdentificationRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class CustomerIdentificationMapper extends
    BaseMapper<CustomerIdentification, CustomerIdentificationDTO> {

  public abstract CustomerIdentification postRequestToDomain(
      PostCustomerIdentificationRequest postCustomerIdentificationRequest);

}
