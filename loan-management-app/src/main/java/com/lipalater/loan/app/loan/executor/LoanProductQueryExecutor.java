package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.domain.loan.handler.ProductService;
import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.dto.LoanProductListQry;
import com.lipalater.loan.dto.loan.LoanProductDTO;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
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

    public PageResponse<LoanProductDTO> list(LoanProductListQry loanProductListQry) {
        PageResponse<Product> pageResponse = productService.findAll(loanProductListQry);
        return PageResponse.of(productMapper.toDTOList(pageResponse.getData()), pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
    }
}
