package com.lipalater.loan.infrastracture.loan;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.enums.ProductStatus;
import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.domain.loan.repository.ProductRepository;
import com.lipalater.loan.infrastracture.loan.entity.ProductEntity;
import com.lipalater.loan.infrastracture.loan.mapper.ProductMapper;
import com.lipalater.loan.infrastracture.loan.repository.ProductJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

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
    public Product changeStatus(Integer id, String status) {
        ProductEntity productEntity = productJpaRepository.findById(id).orElseThrow(() -> ExceptionFactory.notFound("loan product", id));
        productEntity.setStatus(ProductStatus.valueOf(status.toUpperCase()));
        return productMapper.toDomain(productJpaRepository.save(productEntity));
    }

    @Override
    public Product save(Product product) {
        ProductEntity entity = productMapper.toEntity(product);
        entity = productJpaRepository.save(entity);
        return productMapper.toDomain(entity);
    }

    @Override
    public Optional<Product> find(Integer id) {
        return productJpaRepository.findById(id).map(productMapper::toDomain);
    }

    @Override
    public Integer delete(Integer id) {
        throw new UnsupportedOperationException();
    }
}
