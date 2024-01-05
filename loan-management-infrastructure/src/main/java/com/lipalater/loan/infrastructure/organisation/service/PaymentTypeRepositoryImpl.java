package com.lipalater.loan.infrastructure.organisation.service;

import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.organisation.repository.PaymentTypeRepository;
import com.lipalater.loan.infrastructure.organisation.entity.PaymentTypeEntity;
import com.lipalater.loan.infrastructure.organisation.mapper.PaymentTypeMapper;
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

  private final PaymentTypeMapper paymentTypeMapper;

  @Override
  public PaymentType findByNameIgnoreCase(String name) {
    return paymentTypeJpaRepository.findByNameIgnoreCase(name).map(paymentTypeMapper::toDomain)
        .orElse(null);
  }

  @Override
  public List<PaymentType> findList() {
    Sort sort = Sort.by(Sort.Direction.DESC, "updatedAt");
    return paymentTypeMapper.toDomainList(paymentTypeJpaRepository.findAll(sort));
  }

  @Override
  public PaymentType save(PaymentType paymentType) {
    PaymentTypeEntity entity = paymentTypeMapper.toEntity(paymentType);
    entity = paymentTypeJpaRepository.save(entity);
    return paymentTypeMapper.toDomain(entity);
  }

  @Override
  public Optional<PaymentType> find(Long id) {
    return paymentTypeJpaRepository.findById(id).map(paymentTypeMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    paymentTypeJpaRepository.deleteById(id);

    return id;
  }
}
