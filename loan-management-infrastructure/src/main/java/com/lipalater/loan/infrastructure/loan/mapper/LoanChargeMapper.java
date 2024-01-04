package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.account.model.LoanCharge;
import com.lipalater.loan.infrastructure.loan.entity.LoanChargeEntity;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface LoanChargeMapper {

  LoanCharge toDomain(LoanChargeEntity chargeEntity);

  List<LoanCharge> toDomainList(List<LoanChargeEntity> entities);

  LoanChargeEntity toEntity(LoanCharge charge);

  List<LoanChargeEntity> toEntityList(List<LoanCharge> chargeList);
}
