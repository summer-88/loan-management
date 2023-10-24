package com.lipalater.loan.infrastracture.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Charge;
import com.lipalater.loan.infrastracture.organisation.entity.ChargeEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ChargeMapper {

    @Named("toDomain")
    Charge toDomain(ChargeEntity chargeEntity);

    @IterableMapping(qualifiedByName = "toDomain")
    List<Charge> toDomainList(List<ChargeEntity> entities);

    ChargeEntity toEntity(Charge charge);
}
