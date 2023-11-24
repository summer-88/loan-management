package com.lipalater.loan.infrastracture.customer.mapper;

import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.dto.data.CustomerDTO;
import com.lipalater.loan.infrastracture.customer.entity.CustomerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CustomerMapper {

  CustomerEntity toEntity(Customer customer);

  Customer toDomain(CustomerEntity customerEntity);

  CustomerDTO toDTO(Customer customer);


}
