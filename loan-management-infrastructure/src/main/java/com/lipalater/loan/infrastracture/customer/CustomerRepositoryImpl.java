package com.lipalater.loan.infrastracture.customer;

import com.lipalater.loan.infrastracture.customer.mapper.CustomerMapper;
import com.lipalater.loan.infrastracture.customer.entity.CustomerEntity;
import com.lipalater.loan.domain.customer.repository.CustomerRepository;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.infrastracture.customer.repository.SpringDataCustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;


@RequiredArgsConstructor
@Repository
public class CustomerRepositoryImpl implements CustomerRepository {

    private final SpringDataCustomerRepository customerRepository;

    private final CustomerMapper customerMapper;

    public Customer getById(Integer customerId){
      CustomerEntity customerEntity = customerRepository.findById(customerId).orElseThrow(ExceptionFactory::dataNotExistException);
      //Convert to Customer
      return customerMapper.toDomain(customerEntity);
    }
}
