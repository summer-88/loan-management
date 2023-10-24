package com.lipalater.loan.domain.loanproduct.repository;

import com.lipalater.loan.domain.loanproduct.model.Product;
import com.lipalater.loan.domain.shared.BaseRepository;

import java.util.List;

public interface ProductRepository extends BaseRepository<Product,Integer> {

    List<Product> findAll();
}
