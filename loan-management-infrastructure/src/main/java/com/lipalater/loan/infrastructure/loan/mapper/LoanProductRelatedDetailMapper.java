package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.LoanProductRelatedDetail;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductRelatedDetailEntity;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class, uses = {MonetaryCurrencyMapper.class})
public interface LoanProductRelatedDetailMapper {

  LoanProductRelatedDetail toDomain(LoanProductRelatedDetailEntity loanProductRelatedDetailEntity);

  LoanProductRelatedDetailEntity toEntity(LoanProductRelatedDetail loanProductRelatedDetail);
}
