package com.lipalater.loan.infrastructure.customer.mapper;

import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.customer.info.CustomerDTO;
import com.lipalater.loan.dto.customer.info.CustomerDetailDTO;
import com.lipalater.loan.dto.customer.info.CustomerSaveCmd;
import com.lipalater.loan.dto.customer.info.PostCustomerRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import com.lipalater.loan.infrastructure.customer.entity.CustomerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class CustomerMapper extends
    BaseMapper<Customer, CustomerDTO, CustomerEntity, CustomerSaveCmd> {

  @Override
  @Named("cmdToDomain")
  @Mapping(target = "displayName", expression = "java(customerSaveCmd.getFirstName() + (customerSaveCmd.getMiddleName() != null && !customerSaveCmd.getMiddleName().equals(\"\") ? \" \" + customerSaveCmd.getMiddleName() : \"\") + \" \" + customerSaveCmd.getLastName())")
  public abstract Customer cmdToDomain(CustomerSaveCmd customerSaveCmd);

  @Mapping(target = "displayName", expression = "java(request.getFirstName() + (request.getMiddleName() != null && !request.getMiddleName().equals(\"\") ? \" \" + request.getMiddleName() : \"\") + \" \" + request.getLastName())")
  public abstract Customer postRequestToDomain(PostCustomerRequest request);

  @Override
  @Named("toEntity")
  @Mapping(target = "office", expression = "java(com.lipalater.loan.infrastructure.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity.class, domain.getOfficeId()))")
  @Mapping(target = "staff", expression = "java(com.lipalater.loan.infrastructure.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastructure.organisation.entity.StaffEntity.class, domain.getStaffId()))")
  public abstract CustomerEntity toEntity(Customer domain);

  @Override
  @Named("toDomain")
  @Mapping(target = "officeId", source = "office.id")
  @Mapping(target = "officeName", source = "office.name")
  @Mapping(target = "staffId", source = "staff.id")
  @Mapping(target = "staffName", expression = "java(entity.getStaff().getFirstName() + \" \" + entity.getStaff().getLastName())")
  public abstract Customer toDomain(CustomerEntity entity);

  @Named("toDetail")
  public abstract CustomerDetailDTO toDetail(Customer customer);
}
