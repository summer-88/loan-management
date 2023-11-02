package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanCharge;
import com.lipalater.loan.infrastracture.loan.entity.ChargeEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ChargeMapper {

    @Named("toDomain")
    LoanCharge toDomain(ChargeEntity chargeEntity);

    @IterableMapping(qualifiedByName = "toDomain")
    List<LoanCharge> toDomainList(List<ChargeEntity> entities);

    @Named("toEntity")
    ChargeEntity toEntity(LoanCharge charge);

    @IterableMapping(qualifiedByName = "toEntity")
    List<ChargeEntity> toEntityList(List<LoanCharge> chargeList);
}
