package com.lipalater.loan.infrastracture.system;

import com.lipalater.loan.domain.system.model.Audit;
import com.lipalater.loan.domain.system.repository.AuditRepository;
import com.lipalater.loan.infrastracture.system.entity.AuditEntity;
import com.lipalater.loan.infrastracture.system.mapper.AuditMapper;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class AuditRepositoryImpl implements AuditRepository {

  private final AuditJpaRepository auditJpaRepository;

  private final AuditMapper auditMapper;

  @Override
  public Audit save(Audit audit) {
    return auditMapper.toDomain(auditJpaRepository.save(auditMapper.toEntity(audit)));
  }

  @Override
  public Optional<Audit> find(Long id) {
    return auditJpaRepository.findById(id).map(auditMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }

  interface AuditJpaRepository extends JpaRepository<AuditEntity, Long> {

  }
}
