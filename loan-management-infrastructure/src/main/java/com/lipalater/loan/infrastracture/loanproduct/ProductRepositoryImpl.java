package com.lipalater.loan.infrastracture.loanproduct;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loanproduct.model.Product;
import com.lipalater.loan.domain.loanproduct.repository.ProductRepository;
import com.lipalater.loan.infrastracture.loanproduct.entity.ProductEntity;
import com.lipalater.loan.infrastracture.loanproduct.mapper.ProductMapper;
import com.lipalater.loan.infrastracture.loanproduct.repository.ProductJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@RequiredArgsConstructor
@Repository
public class ProductRepositoryImpl implements ProductRepository {

    private final ProductJpaRepository productJpaRepository;

    private final ProductMapper productMapper;

    @Override
    public List<Product> findAll() {
        return productMapper.toDomainList(productJpaRepository.findAll());
    }

    @Override
    public Product save(Product product) {
        ProductEntity entity = productMapper.toEntity(product);
        entity = productJpaRepository.save(entity);
        return productMapper.toDomain(entity);
    }

    @Override
    public Product find(Integer id) {
        return productJpaRepository.findById(id).map(productMapper::toDomain)
                .orElseThrow(() -> ExceptionFactory.notFound("Product", id));
    }

    @Override
    public Integer delete(Integer id) {
        throw new UnsupportedOperationException();
    }
}
