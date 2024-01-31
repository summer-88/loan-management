package com.lipalater.loan.domain.accounting.repository;

import com.lipalater.loan.domain.accounting.model.ProductToGLAccountMapping;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import java.util.List;

public interface ProductToGLAccountMappingRepository extends
    BaseRepository<ProductToGLAccountMapping, Long> {

  List<ProductToGLAccountMapping> findByGlAccountId(Long glAccountId);

  List<ProductToGLAccountMapping> findAllByGlAccountTypeAndProductIdAndProductType(
      GLAccountType glAccountType, Long productId, PortfolioProductType productType);

  List<ProductToGLAccountMapping> findByProductId(Long productId, String productType,
      Integer financialAccountType);

  ProductToGLAccountMapping findCoreProductToFinAccountMapping(Long productId, String productType,
      Integer financialAccountType);

  ProductToGLAccountMapping findByProductIdAndProductTypeAndFinancialAccountTypeAndPaymentType(
      Long productId, String productType,
      Integer financialAccountType, Long paymentType);

  ProductToGLAccountMapping findProductIdAndProductTypeAndFinancialAccountTypeAndChargeId(
      Long productId, String productType, int financialAccountType, Long chargeId);
}
