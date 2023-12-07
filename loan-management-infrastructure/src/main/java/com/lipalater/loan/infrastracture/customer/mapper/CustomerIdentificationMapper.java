package com.lipalater.loan.infrastracture.customer.mapper;

import com.lipalater.loan.domain.customer.model.CustomerIdentification;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.customer.identification.CustomerIdentificationDTO;
import com.lipalater.loan.dto.customer.identification.CustomerIdentificationSaveCmd;
import com.lipalater.loan.infrastracture.common.mapper.BaseMapper;
import com.lipalater.loan.infrastracture.customer.entity.CustomerIdentificationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class CustomerIdentificationMapper extends
    BaseMapper<CustomerIdentification, CustomerIdentificationDTO, CustomerIdentificationEntity> {

  @Mapping(target = "identifierType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.customer.enums.IdentifierType.class, customerIdentificationSaveCmd.getIdentifierType()))")
  public abstract CustomerIdentification cmdToDomain(
      CustomerIdentificationSaveCmd customerIdentificationSaveCmd);

  @Override
  @Named("toDomain")
  @Mapping(target = "customerId", source = "customer.id")
  @Mapping(target = "displayName", source = "customer.displayName")
  public abstract CustomerIdentification toDomain(CustomerIdentificationEntity entity);

  @Override
  @Named("toDTO")
  @Mapping(target = "identifierType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(customerIdentification.getIdentifierType()))")
  public abstract CustomerIdentificationDTO toDTO(CustomerIdentification customerIdentification);

  @Override
  @Named("toEntity")
  @Mapping(target = "customer", expression = "java(com.lipalater.loan.infrastracture.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastracture.customer.entity.CustomerEntity.class, domain.getCustomerId()))")
  public abstract CustomerIdentificationEntity toEntity(CustomerIdentification domain);
}
