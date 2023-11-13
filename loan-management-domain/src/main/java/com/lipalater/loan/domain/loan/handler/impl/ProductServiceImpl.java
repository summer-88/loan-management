package com.lipalater.loan.domain.loan.handler.impl;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.handler.ProductService;
import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.domain.loan.repository.ProductRepository;
import com.lipalater.loan.dto.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Integer save(Product product) {
        return productRepository.save(product).getId();
    }

    @Override
    public Product findById(Integer id) {
        return productRepository.find(id).orElseThrow(() -> ExceptionFactory.notFound("loan product", id));
    }

    @Override
    public PageResponse<Product> findAll(LoanProductListQry loanProductListQry) {
        return productRepository.findAll(loanProductListQry);
    }

    @Override
    public Integer changeStatus(Integer id, String status) {
        return productRepository.changeStatus(id, status).getId();
    }
}
