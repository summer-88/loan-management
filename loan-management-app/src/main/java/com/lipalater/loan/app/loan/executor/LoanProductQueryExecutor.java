package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.domain.loan.repository.ProductRepository;
import com.lipalater.loan.dto.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoanProductQueryExecutor {

    private final ProductRepository productRepository;

    public Product execute(Integer id) {
        return productRepository.find(id).orElse(null);
    }

    public PageResponse<Product> list(LoanProductListQry loanProductListQry) {
        return productRepository.findAll(loanProductListQry);
    }
}
