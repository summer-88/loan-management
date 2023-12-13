package com.lipalater.loan.infrastracture.system.mapper;

import com.lipalater.loan.domain.system.model.Audit;
import com.lipalater.loan.infrastracture.config.MapstructMapperConfig;
import com.lipalater.loan.infrastracture.system.entity.AuditEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class)
public interface AuditMapper {

  Audit toDomain(AuditEntity auditEntity);

  void updateDomain(AuditEntity auditEntity, @MappingTarget Audit audit);

  AuditEntity toEntity(Audit audit);
}
