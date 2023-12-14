package com.lipalater.loan.infrastracture.accounting;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.infrastracture.accounting.entity.GLAccountEntity;
import com.lipalater.loan.infrastracture.accounting.mapper.GLAccountMapper;
import com.lipalater.loan.infrastracture.accounting.repository.GLAccountJpaRepository;
import jakarta.transaction.Transactional;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class GLAccountRepositoryImpl implements GLAccountRepository {

  private final GLAccountJpaRepository glAccountJpaRepository;

  private final GLAccountMapper glAccountMapper;

  @Override
  @Transactional
  public GLAccount save(GLAccount glAccount) {
    GLAccountEntity entity = glAccountMapper.toEntity(glAccount);
    entity = glAccountJpaRepository.save(entity);
    return glAccountMapper.toDomain(entity);
  }

  @Override
  @Transactional
  public Optional<GLAccount> find(Long id) {
    return glAccountJpaRepository.findById(id).map(glAccountMapper::toDomain);
  }

  @Override
  @Transactional
  public Long delete(Long id) {
    glAccountJpaRepository.deleteById(id);

    return id;
  }

  @Override
  @Transactional
  public GLAccount findByGlCodeAndNameIgnoreCase(String glCode, String name) {
    return glAccountMapper.toDomain(
        glAccountJpaRepository.findByGlCodeAndNameIgnoreCase(glCode, name));
  }
}
