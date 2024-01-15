package com.lipalater.loan.infrastructure.organisation.service;

import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.organisation.repository.PaymentTypeRepository;
import com.lipalater.loan.infrastructure.organisation.repository.PaymentTypeJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class PaymentTypeRepositoryImpl implements PaymentTypeRepository {

  private final PaymentTypeJpaRepository paymentTypeJpaRepository;

  @Override
  public PaymentType findByNameIgnoreCase(String name) {
    return paymentTypeJpaRepository.findByNameIgnoreCase(name).orElse(null);
  }

  @Override
  public List<PaymentType> findList() {
    Sort sort = Sort.by(Sort.Direction.DESC, "updatedAt");
    return paymentTypeJpaRepository.findAll(sort);
  }

  @Override
  public PaymentType save(PaymentType paymentType) {
    return paymentTypeJpaRepository.save(paymentType);
  }

  @Override
  public Optional<PaymentType> find(Long id) {
    return paymentTypeJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    paymentTypeJpaRepository.deleteById(id);

    return id;
  }
}
