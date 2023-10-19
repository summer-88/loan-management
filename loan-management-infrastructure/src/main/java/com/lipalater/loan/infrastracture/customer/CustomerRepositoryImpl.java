package com.lipalater.loan.infrastracture.customer;

import com.lipalater.loan.domain.customer.repository.CustomerRepository;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.infrastracture.customer.entity.CustomerEntity;
import com.lipalater.loan.infrastracture.customer.mapper.CustomerMapper;
import com.lipalater.loan.infrastracture.customer.repository.CustomerEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;


@RequiredArgsConstructor
@Repository
public class CustomerRepositoryImpl implements CustomerRepository {

    private final CustomerEntityRepository customerEntityRepository;

    private final CustomerMapper customerMapper;

    @Override
    public Customer save(Customer customer) {
        CustomerEntity entity = customerMapper.toEntity(customer);
        entity = customerEntityRepository.save(entity);
        return customerMapper.toDomain(entity);
    }

    @Override
    public Customer find(Integer id){
      CustomerEntity customerEntity = customerEntityRepository.findById(id).orElseThrow(ExceptionFactory::dataNotExistException);
      //Convert to Customer
      return customerMapper.toDomain(customerEntity);
    }

    @Override
    public void delete(Integer id) {
        customerEntityRepository.deleteById(id);
    }
}
