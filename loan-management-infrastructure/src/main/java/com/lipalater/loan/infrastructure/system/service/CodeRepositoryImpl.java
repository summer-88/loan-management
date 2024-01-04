package com.lipalater.loan.infrastructure.system.service;

import com.lipalater.loan.domain.system.model.Code;
import com.lipalater.loan.domain.system.repository.CodeRepository;
import com.lipalater.loan.infrastructure.system.entity.CodeEntity;
import com.lipalater.loan.infrastructure.system.mapper.CodeMapper;
import com.lipalater.loan.infrastructure.system.repository.CodeJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class CodeRepositoryImpl implements CodeRepository {

  private final CodeJpaRepository codeJpaRepository;

  private final CodeMapper codeMapper;

  @Override
  @Transactional
  public Code save(Code code) {
    CodeEntity entity = codeMapper.toEntity(code);
    entity = codeJpaRepository.save(entity);
    return codeMapper.toDomain(entity);
  }

  @Override
  @Transactional
  public Optional<Code> find(Long id) {
    return codeJpaRepository.findById(id).map(codeMapper::toDomain);
  }

  @Override
  @Transactional
  public Long delete(Long id) {
    codeJpaRepository.deleteById(id);
    return id;
  }

  @Override
  @Transactional
  public Code findByNameIgnoreCase(String name) {
    return codeJpaRepository.findByNameIgnoreCase(name).map(codeMapper::toDomain).orElse(null);
  }

  @Override
  @Transactional
  public List<Code> findAll() {
    return codeMapper.toDomainList(codeJpaRepository.findAll());
  }
}
