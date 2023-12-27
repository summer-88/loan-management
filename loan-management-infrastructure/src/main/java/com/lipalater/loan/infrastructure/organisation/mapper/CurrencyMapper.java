package com.lipalater.loan.infrastructure.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import com.lipalater.loan.infrastructure.organisation.entity.AllCurrencyEntity;
import com.lipalater.loan.infrastructure.organisation.entity.CurrencyEntity;
import java.util.List;
import java.util.Set;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CurrencyMapper {

  @Named("toDomain")
  Currency toDomain(CurrencyEntity currencyEntity);

  @Named("allToDomain")
  Currency toDomain(AllCurrencyEntity allCurrencyEntity);

  @Named("toEntity")
  CurrencyEntity toEntity(Currency currency);

  @Named("toDto")
  CurrencyDto toDto(Currency currency);

  @IterableMapping(qualifiedByName = "toDomain")
  List<Currency> toDomainList(List<CurrencyEntity> entities);

  @IterableMapping(qualifiedByName = "allToDomain")
  List<Currency> allToDomainList(List<AllCurrencyEntity> entities);

  @IterableMapping(qualifiedByName = "toEntity")
  Set<CurrencyEntity> toEntitySet(Set<Currency> currencies);
}
