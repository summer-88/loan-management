package com.lipalater.loan.infrastructure.accounting.service;

import com.lipalater.loan.domain.accounting.model.PaymentDetail;
import com.lipalater.loan.domain.accounting.repository.PaymentDetailRepository;
import com.lipalater.loan.infrastructure.accounting.entity.PaymentDetailEntity;
import com.lipalater.loan.infrastructure.accounting.mapper.PaymentDetailMapper;
import com.lipalater.loan.infrastructure.accounting.repository.PaymentDetailJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Repository
public class PaymentDetailRepositoryImpl implements PaymentDetailRepository {

  private final PaymentDetailMapper paymentDetailMapper;

  private final PaymentDetailJpaRepository paymentDetailJpaRepository;

  @Override
  @Transactional
  public PaymentDetail save(PaymentDetail paymentDetail) {
    PaymentDetailEntity entity = paymentDetailMapper.toEntity(paymentDetail);
    entity = paymentDetailJpaRepository.save(entity);
    return paymentDetailMapper.toDomain(entity);
  }

  @Override
  public Optional<PaymentDetail> find(Long id) {
    return paymentDetailJpaRepository.findById(id).map(paymentDetailMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }
}
