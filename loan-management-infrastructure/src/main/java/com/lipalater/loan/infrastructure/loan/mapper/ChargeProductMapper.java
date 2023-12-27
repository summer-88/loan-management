package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanChargeProduct;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanChargeProductEntity;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class)
public interface ChargeProductMapper {

  @Mapping(target = "currency", ignore = true)
  LoanChargeProduct toDomain(LoanChargeProductEntity chargeEntity);

  List<LoanChargeProduct> toDomainList(List<LoanChargeProductEntity> entities);

  @Mapping(target = "currencyCode", ignore = true)
  LoanChargeProductEntity toEntity(LoanChargeProduct charge);

  List<LoanChargeProductEntity> toEntityList(List<LoanChargeProduct> charges);

  @Mapping(target = "currency", ignore = true)
  void updateDomain(LoanChargeProductEntity chargeEntity, @MappingTarget LoanChargeProduct charge);
}
