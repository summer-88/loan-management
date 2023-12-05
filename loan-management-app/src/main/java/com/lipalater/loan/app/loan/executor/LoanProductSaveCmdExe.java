package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.app.DataValidator;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.loan.enums.ProductStatus;
import com.lipalater.loan.domain.loan.model.LoanProduct;
import com.lipalater.loan.domain.loan.repository.LoanProductRepository;
import com.lipalater.loan.dto.loan.product.LoanProductSaveCmd;
import com.lipalater.loan.infrastracture.loan.mapper.LoanProductMapper;
import io.vavr.control.Either;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class LoanProductSaveCmdExe {

  private final LoanProductRepository loanProductRepository;

  private final LoanProductMapper loanProductMapper;

  public LoanProduct execute(LoanProductSaveCmd loanProductSaveCmd) {
    DataValidator dataValidator = DataValidator
        .forData(loanProductSaveCmd)
        .addValidator(p -> {
          if (p.getId() != null) {
            if (!p.getStatus().equalsIgnoreCase(ProductStatus.DRAFT.toString())) {
              return Either.right("Product status error");
            }

            LoanProduct loanProduct = loanProductRepository.find(p.getId()).orElse(null);

            if (!loanProduct.getStatus().equals(ProductStatus.DRAFT)) {
              return Either.right("Only draft status can be edited");
            }
          }

          return Either.left(Boolean.TRUE);
        });

    Assert.isTrue(dataValidator.validateData(), dataValidator.getErrorMessage());

    return loanProductRepository.save(loanProductMapper.cmdToDomain(loanProductSaveCmd));
  }

  public LoanProduct executeStatus(Long id, String status) {
    DataValidator dataValidator = DataValidator
        .forData(id)
        .addValidator(i -> {
          LoanProduct loanProduct = loanProductRepository.find(i).orElse(null);

          // TODO 校验有激活的贷款的对应商品不能下线

          return Either.left(Boolean.TRUE);
        });

    Assert.isTrue(dataValidator.validateData(), dataValidator.getErrorMessage());

    return loanProductRepository.changeStatus(id, status);
  }
}
