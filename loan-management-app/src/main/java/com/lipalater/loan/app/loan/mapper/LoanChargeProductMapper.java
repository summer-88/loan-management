package com.lipalater.loan.app.loan.mapper;

import com.lipalater.loan.app.loan.command.LoanChargeProductCreateCommand;
import com.lipalater.loan.domain.loan.model.LoanChargeProduct;
import com.lipalater.loan.dto.loan.charge.ChargeProductDto;
import com.lipalater.loan.dto.loan.charge.PostChargeProductRequest;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface LoanChargeProductMapper {

  LoanChargeProductCreateCommand postRequestToCommand(
      PostChargeProductRequest postChargeProductRequest);
  ChargeProductDto domainToDto(LoanChargeProduct loanChargeProduct);
}
