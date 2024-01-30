package com.lipalater.loan.infrastructure.accounting.service;

import com.lipalater.loan.domain.accounting.model.ProductToGLAccountMapping;
import com.lipalater.loan.domain.accounting.repository.ProductToGLAccountMappingRepository;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import com.lipalater.loan.infrastructure.accounting.repository.ProductToGLAccountMappingJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class ProductToGLAccountMappingRepositoryImpl implements
    ProductToGLAccountMappingRepository {

  private final ProductToGLAccountMappingJpaRepository productToGLAccountMappingJpaRepository;

  @Override
  public ProductToGLAccountMapping save(ProductToGLAccountMapping productToGLAccountMapping) {
    return productToGLAccountMappingJpaRepository.saveAndFlush(productToGLAccountMapping);
  }

  @Override
  public Optional<ProductToGLAccountMapping> find(Long id) {
    return productToGLAccountMappingJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    productToGLAccountMappingJpaRepository.deleteById(id);
    return id;
  }

  @Override
  public List<ProductToGLAccountMapping> findByGlAccountId(Long glAccountId) {
    return productToGLAccountMappingJpaRepository.findByGlAccountId(glAccountId);
  }

  @Override
  public List<ProductToGLAccountMapping> findAllByGlAccountTypeAndProductIdAndProductType(
      GLAccountType glAccountType, Long productId, PortfolioProductType productType) {
    return productToGLAccountMappingJpaRepository.findAllByGlAccount_TypeAndProductIdAndProductType(
        glAccountType, productId, productType);
  }


  @Override
  public List<ProductToGLAccountMapping> findByProductId(Long productId, String productType,
      Integer financialAccountType) {
    return productToGLAccountMappingJpaRepository.findProductMappingByProductIdAndProductTypeAndFinancialAccountType(
        productId, productType,
        financialAccountType);
  }

  @Override
  public ProductToGLAccountMapping findCoreProductToFinAccountMapping(Long productId,
      String productType, Integer financialAccountType) {
    return productToGLAccountMappingJpaRepository.findCoreProductToFinAccountMapping(productId,
        productType, financialAccountType);
  }

  @Override
  public ProductToGLAccountMapping findByProductIdAndProductTypeAndFinancialAccountTypeAndPaymentType(
      Long productId, String productType,
      Integer financialAccountType, Long paymentType) {
    return productToGLAccountMappingJpaRepository.findByProductIdAndProductTypeAndFinancialAccountTypeAndPaymentType(
        productId, productType, financialAccountType, paymentType);
  }

  @Override
  public ProductToGLAccountMapping findProductIdAndProductTypeAndFinancialAccountTypeAndChargeId(
      Long productId, String productType, int financialAccountType, Long chargeId) {
    return productToGLAccountMappingJpaRepository.findProductIdAndProductTypeAndFinancialAccountTypeAndChargeId(
        productId, productType, financialAccountType, chargeId);
  }
}
