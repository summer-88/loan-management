package com.lipalater.loan.infrastructure.common.mapper;

import com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity;
import org.springframework.stereotype.Component;

@Component
public class OfficeExpansionMapper {

  public OfficeEntity mapOffice(Long parentId) {
    if (parentId != null) {
      OfficeEntity parentEntity = new OfficeEntity();
      parentEntity.setId(parentId);
      return parentEntity;
    }
    return null;
  }
}
