package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.dto.loan.product.FundDTO;
import com.lipalater.loan.infrastracture.config.MapstructMapperConfig;
import com.lipalater.loan.infrastracture.loan.entity.FundEntity;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface FundMapper {

  Fund toDomain(FundEntity fundEntity);

  FundEntity toEntity(Fund fund);

  FundDTO toDto(Fund fund);
}
