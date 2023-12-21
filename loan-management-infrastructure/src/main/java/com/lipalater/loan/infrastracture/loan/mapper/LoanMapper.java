package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.Loan;
import com.lipalater.loan.infrastracture.loan.entity.LoanEntity;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface LoanMapper {

  void update(LoanEntity loanEntity, @MappingTarget Loan loan);

  @Named("toDomain")
  Loan toDomain(LoanEntity loanEntity);

  @IterableMapping(qualifiedByName = "toDomain")
  List<Loan> toDomainList(List<LoanEntity> entities);

  LoanEntity toEntity(Loan loan);
}
