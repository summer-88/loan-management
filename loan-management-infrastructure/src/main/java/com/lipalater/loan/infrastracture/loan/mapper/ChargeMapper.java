package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.Loan;
import com.lipalater.loan.infrastracture.loan.entity.ChargeEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ChargeMapper {

    @Named("toDomain")
    Loan.Charge toDomain(ChargeEntity chargeEntity);

    @IterableMapping(qualifiedByName = "toDomain")
    List<Loan.Charge> toDomainList(List<ChargeEntity> entities);

    @Named("toEntity")
    ChargeEntity toEntity(Loan.Charge charge);

    @IterableMapping(qualifiedByName = "toEntity")
    List<ChargeEntity> toEntityList(List<Loan.Charge> chargeList);
}
