package com.lipalater.loan.infrastracture.customer;

import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.customer.repository.CustomerRepository;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastracture.customer.entity.CustomerEntity;
import com.lipalater.loan.infrastracture.customer.mapper.CustomerMapper;
import com.lipalater.loan.infrastracture.customer.repository.CustomerJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@RequiredArgsConstructor
@Repository
public class CustomerRepositoryImpl implements CustomerRepository {

    private final CustomerJpaRepository customerJpaRepository;

    private final CustomerMapper customerMapper;

    @Override
    public Customer save(Customer customer) {
        CustomerEntity entity = customerMapper.toEntity(customer);
        entity = customerJpaRepository.save(entity);
        return customerMapper.toDomain(entity);
    }

    @Override
    public Optional<Customer> find(Integer id){
      return customerJpaRepository.findById(id).map(customerMapper::toDomain);
    }

    @Override
    public Integer delete(Integer id) {
        customerJpaRepository.deleteById(id);

        return id;
    }

    @Override
    public PageResponse<Customer> page(PageQuery pageQuery) {
        return null;
    }
}
