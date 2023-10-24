package com.lipalater.loan.infrastracture.loan;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.domain.loan.repository.ProductRepository;
import com.lipalater.loan.infrastracture.loan.entity.ProductEntity;
import com.lipalater.loan.infrastracture.loan.mapper.ProductMapper;
import com.lipalater.loan.infrastracture.loan.repository.ProductJpaRepository;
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
