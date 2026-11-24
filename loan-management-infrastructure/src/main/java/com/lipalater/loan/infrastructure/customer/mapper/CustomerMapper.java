package com.lipalater.loan.infrastructure.customer.mapper;

import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.customer.model.CustomerIdentification;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.customer.identification.CustomerIdentificationDTO;
import com.lipalater.loan.dto.customer.info.CustomerDTO;
import com.lipalater.loan.dto.customer.info.CustomerDetailDTO;
import com.lipalater.loan.dto.customer.info.PostCustomerRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class CustomerMapper extends
    BaseMapper<Customer, CustomerDTO> {

  @Mapping(target = "displayName", expression = "java(request.getFirstName() + (request.getMiddleName() != null && !request.getMiddleName().equals(\"\") ? \" \" + request.getMiddleName() : \"\") + \" \" + request.getLastName())")
  @Mapping(target = "office", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.organisation.model.Office.class, request.getOfficeId()))")
  @Mapping(target = "staff", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.organisation.model.Staff.class, request.getStaffId()))")
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "identifiers", ignore = true)
  public abstract Customer postRequestToDomain(PostCustomerRequest request);

  @Named("toDetail")
  @Mapping(target = "officeId", source = "office.id")
  @Mapping(target = "officeName", source = "office.name")
  @Mapping(target = "staffId", source = "staff.id")
  @Mapping(target = "staffName", expression = "java(customer.getStaff() == null ? null : customer.getStaff().getFirstName() + \" \" + customer.getStaff().getLastName())")
  public abstract CustomerDetailDTO toDetail(Customer customer);

  @Named("toDTO")
  @Mapping(target = "officeId", source = "office.id")
  @Mapping(target = "officeName", source = "office.name")
  @Mapping(target = "staffId", source = "staff.id")
  @Mapping(target = "staffName", expression = "java(customer.getStaff() == null ? null : customer.getStaff().getFirstName() + \" \" + customer.getStaff().getLastName())")
  public abstract CustomerDTO toDTO(Customer customer);

  @Mapping(target = "customerId", source = "customer.id")
  public abstract CustomerIdentificationDTO toIdentificationDTO(
      CustomerIdentification customerIdentification);
}
