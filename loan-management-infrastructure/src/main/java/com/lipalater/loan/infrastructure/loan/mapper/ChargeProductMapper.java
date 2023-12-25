package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanChargeProduct;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanChargeProductEntity;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface ChargeProductMapper {

  LoanChargeProduct toDomain(LoanChargeProductEntity chargeEntity);

  List<LoanChargeProduct> toDomainList(List<LoanChargeProductEntity> entities);

  LoanChargeProductEntity toEntity(LoanChargeProduct charge);

  List<LoanChargeProductEntity> toEntityList(List<LoanChargeProduct> charges);
}
