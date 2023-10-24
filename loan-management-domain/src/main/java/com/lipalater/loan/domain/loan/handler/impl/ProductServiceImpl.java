package com.lipalater.loan.domain.loan.handler.impl;

import com.lipalater.loan.domain.loan.handler.ProductService;
import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.domain.loan.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Integer save(Product product) {
        return productRepository.save(product).getId();
    }

    @Override
    public Product findById(Integer id) {
        return productRepository.find(id);
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }
}
