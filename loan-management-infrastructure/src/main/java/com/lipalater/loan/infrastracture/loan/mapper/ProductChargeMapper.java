package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.ProductCharge;
import com.lipalater.loan.infrastracture.loan.entity.ProductChargeEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductChargeMapper {

    @Named("toDomain")
    ProductCharge toDomain(ProductChargeEntity chargeEntity);

    @IterableMapping(qualifiedByName = "toDomain")
    List<ProductCharge> toDomainList(List<ProductChargeEntity> entities);

    ProductChargeEntity toEntity(ProductCharge charge);
}
