package com.lipalater.loan.app.loan.mapper;

import com.lipalater.loan.app.loan.command.ChargeProductCreateCommand;
import com.lipalater.loan.domain.loan.model.ChargeProduct;
import com.lipalater.loan.dto.loan.charge.ChargeProductDto;
import com.lipalater.loan.dto.loan.charge.PostChargeProductRequest;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapstructMapperConfig.class)
public interface LoanChargeProductMapper {

  ChargeProductCreateCommand postRequestToCommand(
      PostChargeProductRequest postChargeProductRequest);

  @Mapping(target = "currency", ignore = true)
  ChargeProductDto domainToDto(ChargeProduct chargeProduct);
}
