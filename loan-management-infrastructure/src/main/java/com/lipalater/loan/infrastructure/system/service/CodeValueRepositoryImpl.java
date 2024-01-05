package com.lipalater.loan.infrastructure.system.service;

import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.repository.CodeValueRepository;
import com.lipalater.loan.infrastructure.system.entity.CodeValueEntity;
import com.lipalater.loan.infrastructure.system.mapper.CodeValueMapper;
import com.lipalater.loan.infrastructure.system.repository.CodeValueJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class CodeValueRepositoryImpl implements CodeValueRepository {

  private final CodeValueJpaRepository codeValueJpaRepository;

  private final CodeValueMapper codeValueMapper;

  @Override
  @Transactional
  public CodeValue save(CodeValue codeValue) {
    CodeValueEntity entity = codeValueMapper.toEntity(codeValue);
    entity = codeValueJpaRepository.save(entity);
    return codeValueMapper.toDomain(entity);
  }

  @Override
  @Transactional
  public Optional<CodeValue> find(Long id) {
    return codeValueJpaRepository.findById(id).map(codeValueMapper::toDomain);
  }

  @Override
  @Transactional
  public Long delete(Long id) {
    codeValueJpaRepository.deleteById(id);
    return id;
  }

  @Override
  @Transactional
  public CodeValue findByLabelIgnoreCase(String label) {
    return codeValueJpaRepository.findByLabelIgnoreCase(label).map(codeValueMapper::toDomain)
        .orElse(null);
  }

  @Override
  @Transactional
  public List<CodeValue> findByCodeId(Long codeId) {
    return codeValueMapper.toDomainList(codeValueJpaRepository.findByCodeId(codeId));
  }

  @Override
  @Transactional
  public CodeValue findByCodeNameAndId(String codeName, Long id) {
    return codeValueMapper.toDomain(codeValueJpaRepository.findByCodeNameAndId(codeName, id));
  }

  @Override
  @Transactional
  public List<CodeValue> findByCodeName(String codeName) {
    return codeValueMapper.toDomainList(codeValueJpaRepository.findByCodeName(codeName));
  }
}
