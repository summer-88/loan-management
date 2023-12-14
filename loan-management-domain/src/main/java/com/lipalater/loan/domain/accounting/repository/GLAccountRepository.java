package com.lipalater.loan.domain.accounting.repository;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.shared.BaseRepository;

public interface GLAccountRepository extends BaseRepository<GLAccount, Long> {

  GLAccount findByGlCodeAndNameIgnoreCase(String glCode, String name);
}
