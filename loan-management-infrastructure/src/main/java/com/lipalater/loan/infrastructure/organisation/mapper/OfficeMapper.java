package com.lipalater.loan.infrastructure.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.dto.organization.office.OfficeDTO;
import com.lipalater.loan.dto.organization.office.data.OfficeData;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapstructMapperConfig.class)
public interface OfficeMapper {

  @Mapping(target = "parentName", source = "parent.name")
  @Mapping(target = "parentId", source = "parent.id")
  OfficeDTO toDTO(Office office);

  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  OfficeDTO toDTO(OfficeData officeData);

  List<OfficeDTO> toDTOList(List<Office> officeList);
}
