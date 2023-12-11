package com.lipalater.loan.domain.organisation.handler;

import com.lipalater.loan.domain.organisation.model.PaymentType;
import java.util.List;

public interface PaymentTypeQueryHandler {

  PaymentType findById(Long id);

  List<PaymentType> findList();
}
