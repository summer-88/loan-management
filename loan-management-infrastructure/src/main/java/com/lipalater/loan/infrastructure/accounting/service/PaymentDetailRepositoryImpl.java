package com.lipalater.loan.infrastructure.accounting.service;

import com.lipalater.loan.domain.accounting.model.PaymentDetail;
import com.lipalater.loan.domain.accounting.repository.PaymentDetailRepository;
import com.lipalater.loan.infrastructure.accounting.repository.PaymentDetailJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Repository
public class PaymentDetailRepositoryImpl implements PaymentDetailRepository {

  private final PaymentDetailJpaRepository paymentDetailJpaRepository;

  @Override
  @Transactional
  public PaymentDetail save(PaymentDetail paymentDetail) {
    return paymentDetailJpaRepository.save(paymentDetail);
  }

  @Override
  public Optional<PaymentDetail> find(Long id) {
    return paymentDetailJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }
}
