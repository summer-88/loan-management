package com.lipalater.loan.domain.loan.product.repository;

import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.product.loan.LoanProductListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface LoanProductRepository extends BaseRepository<LoanProduct, Long> {


  PageResponse<LoanProduct> findAll(LoanProductListQry loanProductListQry);

  Page<LoanProduct> findAll(Pageable pageable);

  Optional<LoanProduct> findFirstByName(String name);

  Optional<LoanProduct> findFirstByShortName(String shortName);

}
