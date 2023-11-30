package com.lipalater.loan.infrastracture.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.organization.office.OfficeDTO;
import com.lipalater.loan.dto.organization.office.OfficeSaveCmd;
import com.lipalater.loan.infrastracture.common.mapper.BaseMapper;
import com.lipalater.loan.infrastracture.organisation.entity.OfficeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class OfficeMapper extends BaseMapper<Office, OfficeDTO, OfficeEntity> {
  public abstract Office cmdToDomain(OfficeSaveCmd officeSaveCmd);

  @Override
  @Named("toDomain")
  @Mapping(target = "parentId", source = "parent.id")
  @Mapping(target = "parentName", source = "parent.name")
  public abstract Office toDomain(OfficeEntity entity);

  @Override
  @Named("toEntity")
  @Mapping(target = "parent", expression = "java(mapParent(domain.getParentId()))")
  public abstract OfficeEntity toEntity(Office domain);

  protected OfficeEntity mapParent(Integer parentId) {
    if (parentId != null) {
      OfficeEntity parentEntity = new OfficeEntity();
      parentEntity.setId(parentId);
      return parentEntity;
    }
    return null;
  }
}
