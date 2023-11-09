package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.app.DataValidator;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.loan.enums.ProductStatus;
import com.lipalater.loan.domain.loan.handler.ProductService;
import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.LoanProductSaveCmd;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.loan.mapper.ProductMapper;
import io.vavr.control.Either;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class LoanProductSaveCmdExe {

    private final ProductService productService;

    private final ProductMapper productMapper;

    public SingleResponse<Result> execute(LoanProductSaveCmd loanProductSaveCmd) {
        DataValidator dataValidator = DataValidator
                .forData(loanProductSaveCmd)
                .addValidator(p -> {
                    if (p.getId() != null) {
                        if (!p.getStatus().equalsIgnoreCase(ProductStatus.DRAFT.toString())) {
                            return Either.right("Product status error");
                        }

                        Product product = productService.findById(p.getId());

                        if (!product.getStatus().equals(ProductStatus.DRAFT)) {
                            return Either.right("Only draft status can be edited");
                        }
                    }

                    return Either.left(Boolean.TRUE);
                })
                ;

        Assert.isTrue(dataValidator.validateData(), dataValidator.getErrorMessage());

        return SingleResponse.of(Result.builder().resourceId(productService.save(productMapper.cmdToDomain(loanProductSaveCmd))).build());
    }

    public SingleResponse<Result> executeStatus(Integer id, String status) {
        DataValidator dataValidator = DataValidator
                .forData(id)
                .addValidator(i -> {
                    Product product = productService.findById(i);

                    // TODO 校验有激活的贷款的对应商品不能下线

                    return Either.left(Boolean.TRUE);
                });

        Assert.isTrue(dataValidator.validateData(), dataValidator.getErrorMessage());

        return SingleResponse.of(Result.builder().resourceId(productService.changeStatus(id, status)).build());
    }
}
