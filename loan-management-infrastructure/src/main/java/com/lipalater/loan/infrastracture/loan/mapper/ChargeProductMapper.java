package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.ProductCharge;
import com.lipalater.loan.infrastracture.loan.entity.LoanChargeProductEntity;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ChargeProductMapper {

  @Named("toDomain")
  ProductCharge toDomain(LoanChargeProductEntity chargeEntity);

  @IterableMapping(qualifiedByName = "toDomain")
  List<ProductCharge> toDomainList(List<LoanChargeProductEntity> entities);

  LoanChargeProductEntity toEntity(ProductCharge charge);
}
