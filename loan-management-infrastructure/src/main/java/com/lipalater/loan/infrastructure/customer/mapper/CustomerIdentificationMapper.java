package com.lipalater.loan.infrastructure.customer.mapper;

import com.lipalater.loan.domain.customer.model.CustomerIdentification;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.customer.identification.CustomerIdentificationDTO;
import com.lipalater.loan.dto.customer.identification.PostCustomerIdentificationRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class CustomerIdentificationMapper extends
    BaseMapper<CustomerIdentification, CustomerIdentificationDTO> {

  @Mapping(target = "customer", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.customer.model.Customer.class, postCustomerIdentificationRequest.getCustomerId()))")
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  public abstract CustomerIdentification postRequestToDomain(
      PostCustomerIdentificationRequest postCustomerIdentificationRequest);

  @Override
  @Named("toDTO")
  @Mapping(target = "customerId", source = "customer.id")
  public abstract CustomerIdentificationDTO toDTO(CustomerIdentification domain);

}
