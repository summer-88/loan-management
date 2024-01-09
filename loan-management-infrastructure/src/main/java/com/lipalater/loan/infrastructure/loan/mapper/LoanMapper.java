package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanSummary;
import com.lipalater.loan.dto.loan.account.LoanDto;
import com.lipalater.loan.dto.loan.product.enums.LoanTransactionType;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanEntity;
import com.lipalater.loan.infrastructure.loan.entity.LoanSummaryEntity;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

@Mapper(config = MapstructMapperConfig.class, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LoanMapper {

  @Named("toDto")
  @Mapping(target = "branchName", source = "loanOfficer.office.name")
  @Mapping(target = "officerName", expression = "java(loan.getLoanOfficer().getFirstName() + \" \" + loan.getLoanOfficer().getLastName())")
  @Mapping(target = "customerName", expression = "java(loan.getClient().getFirstName() + (loan.getClient().getMiddleName() != null && !loan.getClient().getMiddleName().equals(\"\") ? \" \" + loan.getClient().getMiddleName() : \"\") + \" \" + loan.getClient().getLastName())")
  @Mapping(target = "loanProductName", source = "loanProduct.name")
  @Mapping(target = "totalPrincipalDisbursed", source = "summary.totalPrincipalDisbursed")
  @Mapping(target = "totalOutstanding", source = "summary.totalOutstanding")
  LoanDto toDto(Loan loan);

  @IterableMapping(qualifiedByName = "toDto")
  List<LoanDto> toDtoList(List<Loan> domains);

  @Named("toDomain")
  Loan toDomain(LoanEntity entity);

  @IterableMapping(qualifiedByName = "toDomain")
  List<Loan> toDomainList(List<LoanEntity> entities);

  LoanSummary summaryMap(LoanSummaryEntity value);

  default Integer map(LoanTransactionType value) {
    return value.getValue();
  }
}
