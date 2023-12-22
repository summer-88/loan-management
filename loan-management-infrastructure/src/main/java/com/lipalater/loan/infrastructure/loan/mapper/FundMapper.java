package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.dto.loan.fund.FundDto;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.FundEntity;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface FundMapper {

  Fund toDomain(FundEntity fundEntity);

  FundEntity toEntity(Fund fund);

  FundDto toDto(Fund fund);
}
