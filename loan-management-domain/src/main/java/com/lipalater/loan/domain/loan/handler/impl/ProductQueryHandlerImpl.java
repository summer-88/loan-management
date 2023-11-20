package com.lipalater.loan.domain.loan.handler.impl;

import com.lipalater.loan.domain.loan.handler.ProductQueryHandler;
import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.domain.loan.repository.ProductRepository;
import com.lipalater.loan.dto.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ProductQueryHandlerImpl implements ProductQueryHandler {

    private final ProductRepository productRepository;

    @Override
    public Product findById(Integer id) {
        return productRepository.find(id).orElse(null);
    }

    @Override
    public PageResponse<Product> findAll(LoanProductListQry loanProductListQry) {
        return productRepository.findAll(loanProductListQry);
    }
}
