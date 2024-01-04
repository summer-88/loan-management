package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.LoanProductBorrowerCycleVariations;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductBorrowerCycleVariationsEntity;
import java.util.Set;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Mapper(config = MapstructMapperConfig.class, uses = {LoanProductMapper.class})
public interface LoanProductBorrowerCycleVariationsMapper {

  @Named("toDomain")
  @Mapping(target = "loanProduct.borrowerCycleVariations", ignore = true)
  LoanProductBorrowerCycleVariations toDomain(LoanProductBorrowerCycleVariationsEntity entity);

  @IterableMapping(qualifiedByName = "toDomain")
  Set<LoanProductBorrowerCycleVariations> toDomainList(
      Set<LoanProductBorrowerCycleVariationsEntity> entities);

  @Named("toEntity")
  @Mapping(target = "loanProduct.borrowerCycleVariations", ignore = true)
  LoanProductBorrowerCycleVariationsEntity toEntity(LoanProductBorrowerCycleVariations domain);

  @IterableMapping(qualifiedByName = "toEntity")
  Set<LoanProductBorrowerCycleVariationsEntity> toEntityList(
      Set<LoanProductBorrowerCycleVariations> domains);

  @Named("updateDomain")
  @Mapping(target = "loanProduct.borrowerCycleVariations", ignore = true)
  void updateDomain(LoanProductBorrowerCycleVariationsEntity entity,
      @MappingTarget LoanProductBorrowerCycleVariations domain);

  @Named("updateEntity")
  @Mapping(target = "loanProduct.borrowerCycleVariations", ignore = true)
  void updateEntity(LoanProductBorrowerCycleVariations domain,
      @MappingTarget LoanProductBorrowerCycleVariationsEntity entity);

}
