package com.lipalater.loan.infrastructure.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.organization.staff.PostStaffRequest;
import com.lipalater.loan.dto.organization.staff.PutStaffRequest;
import com.lipalater.loan.dto.organization.staff.StaffDTO;
import com.lipalater.loan.dto.organization.staff.data.StaffData;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class StaffMapper extends BaseMapper<Staff, StaffDTO> {

  @Mapping(target = "office", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.organisation.model.Office.class, request.getOfficeId()))")
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "status", ignore = true)
  public abstract Staff postRequestToDomain(PostStaffRequest request);

  @Mapping(target = "office", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.organisation.model.Office.class, request.getOfficeId()))")
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "status", ignore = true)
  public abstract Staff putRequestToDomain(PutStaffRequest request);


  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "office.updatedBy", ignore = true)
  @Mapping(target = "office.updatedAt", ignore = true)
  @Mapping(target = "office.createdBy", ignore = true)
  @Mapping(target = "office.createdAt", ignore = true)
  public abstract StaffDTO toDTO(StaffData staffData);
}
