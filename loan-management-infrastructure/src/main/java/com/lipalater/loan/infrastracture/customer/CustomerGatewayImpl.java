package com.lipalater.loan.infrastracture.customer;

import com.lipalater.loan.domain.customer.gateway.CustomerGateway;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.infrastracture.customer.entity.CustomerEntity;
import com.lipalater.loan.infrastracture.customer.mapper.CustomerMapper;
import com.lipalater.loan.infrastracture.customer.repository.SpringDataCustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;


@RequiredArgsConstructor
@Repository
public class CustomerGatewayImpl implements CustomerGateway {

    private final SpringDataCustomerRepository customerRepository;

    private final CustomerMapper customerMapper;

    @Override
    public Customer save(Customer customer) {
        CustomerEntity entity = customerMapper.toEntity(customer);
        entity = customerRepository.save(entity);
        return customerMapper.toDomain(entity);
    }

    @Override
    public Customer find(Integer id){
      CustomerEntity customerEntity = customerRepository.findById(id).orElseThrow(ExceptionFactory::dataNotExistException);
      //Convert to Customer
      return customerMapper.toDomain(customerEntity);
    }

    @Override
    public void delete(Integer id) {
        customerRepository.deleteById(id);
    }
}
