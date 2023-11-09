package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.domain.loan.handler.ProductService;
import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.dto.loan.LoanProductDTO;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.loan.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoanProductQueryExecutor {

    private final ProductService productService;

    private final ProductMapper productMapper;

    public SingleResponse<LoanProductDTO> execute(Integer id) {
        Product product = productService.findById(id);
        return SingleResponse.of(productMapper.toDTO(product));
    }
}
