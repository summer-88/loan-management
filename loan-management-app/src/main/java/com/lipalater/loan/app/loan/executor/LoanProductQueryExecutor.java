package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.domain.loan.handler.ProductQueryHandler;
import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.dto.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoanProductQueryExecutor {

    private final ProductQueryHandler productQueryHandler;

    public Product execute(Integer id) {
        return productQueryHandler.findById(id);
    }

    public PageResponse<Product> page(LoanProductListQry loanProductListQry) {
        return productQueryHandler.findAll(loanProductListQry);
    }
}
