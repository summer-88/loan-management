package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanProductBorrowerCycleVariations;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductBorrowerCycleVariationsEntity;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class)
public interface LoanProductBorrowerCycleVariationsMapper {

  LoanProductBorrowerCycleVariations toDomain(LoanProductBorrowerCycleVariationsEntity entity);

  List<LoanProductBorrowerCycleVariations> toDomainList(
      List<LoanProductBorrowerCycleVariationsEntity> entities);

  LoanProductBorrowerCycleVariationsEntity toEntity(LoanProductBorrowerCycleVariations domain);

  List<LoanProductBorrowerCycleVariationsEntity> toEntityList(
      List<LoanProductBorrowerCycleVariations> domains);

  void updateDomain(LoanProductBorrowerCycleVariationsEntity entity,
      @MappingTarget LoanProductBorrowerCycleVariations domain);

  void updateEntity(LoanProductBorrowerCycleVariations domain,
      @MappingTarget LoanProductBorrowerCycleVariationsEntity entity);
}
