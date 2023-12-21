package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanProductRelatedDetail;
import com.lipalater.loan.infrastracture.config.MapstructMapperConfig;
import com.lipalater.loan.infrastracture.loan.entity.LoanProductRelatedDetailEntity;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface LoanProductRelatedDetailMapper {

  LoanProductRelatedDetail toDomain(LoanProductRelatedDetailEntity loanProductRelatedDetailEntity);

  LoanProductRelatedDetailEntity toEntity(LoanProductRelatedDetail loanProductRelatedDetail);
}
