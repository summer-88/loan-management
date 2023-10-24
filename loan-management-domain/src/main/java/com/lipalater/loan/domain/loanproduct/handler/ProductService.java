package com.lipalater.loan.domain.loanproduct.handler;

import com.lipalater.loan.domain.loanproduct.model.Product;

import java.util.List;

public interface ProductService {

    Integer save(Product product);

    Product findById(Integer id);

    List<Product> findAll();
}
