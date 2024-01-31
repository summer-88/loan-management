package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.domain.accounting.model.ProductToGLAccountMapping;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductToGLAccountMappingJpaRepository extends
    JpaRepository<ProductToGLAccountMapping, Long> {

  List<ProductToGLAccountMapping> findByGlAccountId(Long glAccountId);

  List<ProductToGLAccountMapping> findAllByGlAccount_TypeAndProductIdAndProductType(
      GLAccountType glAccountType, Long productId, PortfolioProductType productType);

  @Query(value = "select * from acc_product_mapping where product_id =:productId and product_type =:productType and financial_account_type=:financialAccountType and payment_type=:paymentType limit 1", nativeQuery = true)
  ProductToGLAccountMapping findByProductIdAndProductTypeAndFinancialAccountTypeAndPaymentType(
      @Param("productId") Long productId, @Param("productType") String productType,
      @Param("financialAccountType") int financialAccountType,
      @Param("paymentType") Long paymentType);

  @Query(value = "select * from acc_product_mapping where product_id =:productId and product_type =:productType and financial_account_type=:financialAccountType and payment_type is NULL and charge_product_id is NULL limit 1", nativeQuery = true)
  List<ProductToGLAccountMapping> findProductMappingByProductIdAndProductTypeAndFinancialAccountType(
      @Param("productId") Long productId,
      @Param("productType") String productType,
      @Param("financialAccountType") int financialAccountType);

  @Query(value = "select * from acc_product_mapping where product_id =:productId and product_type =:productType and financial_account_type=:financialAccountType and payment_type is NULL and charge_product_id is NULL limit 1", nativeQuery = true)
  ProductToGLAccountMapping findCoreProductToFinAccountMapping(@Param("productId") Long productId,
      @Param("productType") String productType,
      @Param("financialAccountType") int financialAccountType);

  @Query(value = "select * from acc_product_mapping where product_id= :productId and product_type= :productType and financial_account_type= :financialAccountType and charge_product_id= :chargeId limit 1", nativeQuery = true)
  ProductToGLAccountMapping findProductIdAndProductTypeAndFinancialAccountTypeAndChargeId(
      @Param("productId") Long productId,
      @Param("productType") String productType,
      @Param("financialAccountType") int financialAccountType,
      @Param("chargeId") Long chargeId);
}