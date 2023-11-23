package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.ProductCharge;
import com.lipalater.loan.infrastracture.loan.entity.ChargeProductEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ChargeProductMapper {

    @Named("toDomain")
    ProductCharge toDomain(ChargeProductEntity chargeEntity);

    @IterableMapping(qualifiedByName = "toDomain")
    List<ProductCharge> toDomainList(List<ChargeProductEntity> entities);

    ChargeProductEntity toEntity(ProductCharge charge);
}
