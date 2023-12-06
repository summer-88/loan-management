package com.lipalater.loan.infrastracture.customer.mapper;

import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.customer.info.CustomerDTO;
import com.lipalater.loan.dto.customer.info.CustomerDetailDTO;
import com.lipalater.loan.dto.customer.info.CustomerSaveCmd;
import com.lipalater.loan.infrastracture.common.mapper.BaseMapper;
import com.lipalater.loan.infrastracture.customer.entity.CustomerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class CustomerMapper extends BaseMapper<Customer, CustomerDTO, CustomerEntity> {

  @Mapping(target = "gender", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.customer.enums.Gender.class, customerSaveCmd.getGender()))")
  @Mapping(target = "maritalStatus", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.customer.enums.MaritalStatus.class, customerSaveCmd.getMaritalStatus()))")
  @Mapping(target = "status", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.customer.enums.CustomerStatus.class, customerSaveCmd.getStatus()))")
  @Mapping(target = "customerType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.customer.enums.CustomerType.class, customerSaveCmd.getCustomerType()))")
  @Mapping(target = "originChannel", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.customer.enums.OriginChannel.class, customerSaveCmd.getOriginChannel()))")
  @Mapping(target = "displayName", expression = "java(customerSaveCmd.getFirstName() + (customerSaveCmd.getMiddleName() != null && !customerSaveCmd.getMiddleName().equals(\"\") ? \" \" + customerSaveCmd.getMiddleName() : \"\") + \" \" + customerSaveCmd.getLastName())")
  public abstract Customer cmdToDomain(CustomerSaveCmd customerSaveCmd);

  @Override
  @Named("toEntity")
  @Mapping(target = "office", expression = "java(com.lipalater.loan.infrastracture.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastracture.organisation.entity.OfficeEntity.class, domain.getOfficeId()))")
  @Mapping(target = "staff", expression = "java(com.lipalater.loan.infrastracture.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastracture.organisation.entity.StaffEntity.class, domain.getStaffId()))")
  public abstract CustomerEntity toEntity(Customer domain);

  @Override
  @Named("toDTO")
  @Mapping(target = "status", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(customer.getStatus()))")
  @Mapping(target = "gender", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(customer.getGender()))")
  @Mapping(target = "maritalStatus", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(customer.getMaritalStatus()))")
  @Mapping(target = "customerType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(customer.getCustomerType()))")
  @Mapping(target = "originChannel", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(customer.getOriginChannel()))")
  public abstract CustomerDTO toDTO(Customer customer);

  @Override
  @Named("toDomain")
  @Mapping(target = "officeId", source = "office.id")
  @Mapping(target = "officeName", source = "office.name")
  @Mapping(target = "staffId", source = "staff.id")
  @Mapping(target = "staffName", expression = "java(entity.getStaff().getFirstName() + \" \" + entity.getStaff().getLastName())")
  public abstract Customer toDomain(CustomerEntity entity);

  @Named("toDetail")
  @Mapping(target = "status", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(customer.getStatus()))")
  @Mapping(target = "gender", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(customer.getGender()))")
  @Mapping(target = "maritalStatus", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(customer.getMaritalStatus()))")
  @Mapping(target = "customerType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(customer.getCustomerType()))")
  @Mapping(target = "originChannel", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(customer.getOriginChannel()))")
  public abstract CustomerDetailDTO toDetail(Customer customer);
}
