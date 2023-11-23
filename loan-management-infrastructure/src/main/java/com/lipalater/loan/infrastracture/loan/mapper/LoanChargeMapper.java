package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanCharge;
import com.lipalater.loan.infrastracture.loan.entity.LoanChargeEntity;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface LoanChargeMapper {

    @Named("toDomain")
    LoanCharge toDomain(LoanChargeEntity chargeEntity);

    @IterableMapping(qualifiedByName = "toDomain")
    List<LoanCharge> toDomainList(List<LoanChargeEntity> entities);

    @Named("toEntity")
    LoanChargeEntity toEntity(LoanCharge charge);

    @IterableMapping(qualifiedByName = "toEntity")
    List<LoanChargeEntity> toEntityList(List<LoanCharge> chargeList);
}
