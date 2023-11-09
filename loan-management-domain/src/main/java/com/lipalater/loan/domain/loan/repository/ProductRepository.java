package com.lipalater.loan.domain.loan.repository;

import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.domain.shared.BaseRepository;

import java.util.List;

public interface ProductRepository extends BaseRepository<Product,Integer> {

    List<Product> findAll();

    Product changeStatus(Integer id, String status);
}
