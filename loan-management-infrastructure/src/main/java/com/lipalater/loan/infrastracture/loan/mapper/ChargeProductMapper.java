package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanChargeProduct;
import com.lipalater.loan.infrastracture.loan.entity.LoanChargeProductEntity;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ChargeProductMapper {

  @Named("toDomain")
  LoanChargeProduct toDomain(LoanChargeProductEntity chargeEntity);

  @IterableMapping(qualifiedByName = "toDomain")
  List<LoanChargeProduct> toDomainList(List<LoanChargeProductEntity> entities);

  LoanChargeProductEntity toEntity(LoanChargeProduct charge);
}
