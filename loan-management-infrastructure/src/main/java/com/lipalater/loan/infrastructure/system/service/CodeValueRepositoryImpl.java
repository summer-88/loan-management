package com.lipalater.loan.infrastructure.system.service;

import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.repository.CodeValueRepository;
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

  @Override
  @Transactional
  public CodeValue save(CodeValue codeValue) {
    return codeValueJpaRepository.save(codeValue);
  }

  @Override
  @Transactional
  public Optional<CodeValue> find(Long id) {
    return codeValueJpaRepository.findById(id);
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
    return codeValueJpaRepository.findByLabelIgnoreCase(label).orElse(null);
  }

  @Override
  @Transactional
  public List<CodeValue> findByCodeId(Long codeId) {
    return codeValueJpaRepository.findByCode_Id(codeId);
  }

  @Override
  @Transactional
  public CodeValue findByCodeNameAndId(String codeName, Long id) {
    return codeValueJpaRepository.findByCode_NameAndId(codeName, id);
  }

  @Override
  @Transactional
  public List<CodeValue> findByCodeName(String codeName) {
    return codeValueJpaRepository.findByCode_Name(codeName);
  }
}
