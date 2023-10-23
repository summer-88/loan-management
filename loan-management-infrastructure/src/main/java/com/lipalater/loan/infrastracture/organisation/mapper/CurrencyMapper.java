package com.lipalater.loan.infrastracture.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.infrastracture.organisation.entity.CurrencyEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CurrencyMapper {

    @Named("toDomain")
    Currency toDomain(CurrencyEntity currencyEntity);

    @IterableMapping(qualifiedByName = "toDomain")
    List<Currency> toDomainList(List<CurrencyEntity> entities);

    CurrencyEntity toEntity(Currency office);
}
