package com.lipalater.loan.domain.organisation.repository;

import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.List;

public interface PaymentTypeRepository extends BaseRepository<PaymentType, Long> {

  PaymentType findByNameIgnoreCase(String name);

  List<PaymentType> findList();
}
