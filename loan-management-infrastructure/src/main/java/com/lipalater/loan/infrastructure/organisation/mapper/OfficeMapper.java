package com.lipalater.loan.infrastructure.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.organization.office.OfficeDTO;
import com.lipalater.loan.dto.organization.office.OfficeSaveCmd;
import com.lipalater.loan.dto.organization.office.PostOfficeRequest;
import com.lipalater.loan.dto.organization.office.PutOfficeRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class OfficeMapper extends
    BaseMapper<Office, OfficeDTO, OfficeEntity, OfficeSaveCmd> {

  public abstract Office postRequestToDomain(PostOfficeRequest request);

  public abstract Office putRequestToDomain(PutOfficeRequest request);

  @Override
  @Named("toDomain")
  @Mapping(target = "parentId", source = "parent.id")
  @Mapping(target = "parentName", source = "parent.name")
  public abstract Office toDomain(OfficeEntity entity);

  @Override
  @Named("toEntity")
  @Mapping(target = "parent", expression = "java(com.lipalater.loan.infrastructure.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity.class, domain.getParentId()))")
  public abstract OfficeEntity toEntity(Office domain);
}
