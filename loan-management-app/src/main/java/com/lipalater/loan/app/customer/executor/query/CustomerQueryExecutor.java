package com.lipalater.loan.app.customer.executor.query;

import com.lipalater.loan.domain.customer.handler.CustomerQueryHandler;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.dto.data.CustomerDTO;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.customer.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class CustomerQueryExecutor {

    private final CustomerQueryHandler customerQueryHandler;

    private final CustomerMapper customerMapper;

    public SingleResponse<CustomerDTO> execute(Integer id) {
        Customer customer = customerQueryHandler.getById(id);
        return SingleResponse.of(customerMapper.toDTO(customer));
    }
}
