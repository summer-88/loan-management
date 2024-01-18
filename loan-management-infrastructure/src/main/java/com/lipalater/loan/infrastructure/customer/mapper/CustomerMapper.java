package com.lipalater.loan.infrastructure.customer.mapper;

import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.util.UserIdNameHandler;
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
  public abstract Customer postRequestToDomain(PostCustomerRequest request);

  @Named("toDetail")
  @Mapping(target = "officeId", source = "office.id")
  @Mapping(target = "officeName", source = "office.name")
  public abstract CustomerDetailDTO toDetail(Customer customer);

  @Named("toDTO")
  @Mapping(target = "officeId", source = "office.id")
  @Mapping(target = "officeName", source = "office.name")
  public abstract CustomerDTO toDTO(Customer customer);
}
