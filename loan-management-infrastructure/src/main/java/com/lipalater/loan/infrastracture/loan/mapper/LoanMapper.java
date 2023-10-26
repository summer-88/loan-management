package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.Loan;
import com.lipalater.loan.infrastracture.loan.entity.LoanEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface LoanMapper {

    @Named("toDomain")
    Loan toDomain(LoanEntity loanEntity);

    @IterableMapping(qualifiedByName = "toDomain")
    List<Loan> toDomainList(List<LoanEntity> entities);

    LoanEntity toEntity(Loan loan);
}
