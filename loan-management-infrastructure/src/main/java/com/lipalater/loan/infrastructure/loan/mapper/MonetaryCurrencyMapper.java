package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.MonetaryCurrencyEntity;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface MonetaryCurrencyMapper {

  MonetaryCurrency toDomain(MonetaryCurrencyEntity monetaryCurrencyEntity);

  MonetaryCurrencyEntity toEntity(MonetaryCurrency monetaryCurrency);

}
