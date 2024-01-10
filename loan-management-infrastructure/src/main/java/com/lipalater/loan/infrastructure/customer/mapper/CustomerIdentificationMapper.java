package com.lipalater.loan.infrastructure.customer.mapper;

import com.lipalater.loan.domain.customer.model.CustomerIdentification;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.customer.identification.CustomerIdentificationDTO;
import com.lipalater.loan.dto.customer.identification.CustomerIdentificationSaveCmd;
import com.lipalater.loan.dto.customer.identification.PostCustomerIdentificationRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import com.lipalater.loan.infrastructure.customer.entity.CustomerIdentificationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class CustomerIdentificationMapper extends
    BaseMapper<CustomerIdentification, CustomerIdentificationDTO, CustomerIdentificationEntity, CustomerIdentificationSaveCmd> {

  public abstract CustomerIdentification postRequestToDomain(
      PostCustomerIdentificationRequest postCustomerIdentificationRequest);

  @Override
  @Named("toDomain")
  @Mapping(target = "customerId", source = "customer.id")
  @Mapping(target = "displayName", source = "customer.displayName")
  public abstract CustomerIdentification toDomain(CustomerIdentificationEntity entity);

  @Override
  @Named("toEntity")
  @Mapping(target = "customer", expression = "java(com.lipalater.loan.infrastructure.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastructure.customer.entity.CustomerEntity.class, domain.getCustomerId()))")
  public abstract CustomerIdentificationEntity toEntity(CustomerIdentification domain);
}
