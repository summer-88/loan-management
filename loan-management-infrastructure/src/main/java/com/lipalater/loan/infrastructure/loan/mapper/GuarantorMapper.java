package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.guarantor.entity.Guarantor;
import com.lipalater.loan.dto.loan.account.LoanGuarantorDto;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(config = MapstructMapperConfig.class)
public interface GuarantorMapper {

  @Named("toDto")
  @Mapping(target = "name", expression = "java(guarantor.getFirstname() + \" \" + guarantor.getLastname())")
  LoanGuarantorDto toDto(Guarantor guarantor);

  @IterableMapping(qualifiedByName = "toDto")
  List<LoanGuarantorDto> toDtoList(List<Guarantor> domains);
}
