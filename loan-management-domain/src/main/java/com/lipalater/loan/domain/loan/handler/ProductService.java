package com.lipalater.loan.domain.loan.handler;

import com.lipalater.loan.domain.loan.model.Product;

import java.util.List;

public interface ProductService {

    Integer save(Product product);

    Product findById(Integer id);

    List<Product> findAll();

    Integer changeStatus(Integer id, String status);
}
