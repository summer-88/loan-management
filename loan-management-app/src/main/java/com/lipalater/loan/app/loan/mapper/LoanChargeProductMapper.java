package com.lipalater.loan.app.loan.mapper;

import com.lipalater.loan.app.loan.command.LoanChargeProductCreateCommand;
import com.lipalater.loan.dto.loan.product.PostChargeProductRequest;
import com.lipalater.loan.infrastracture.config.MapstructMapperConfig;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface LoanChargeProductMapper {

  LoanChargeProductCreateCommand postRequestToCommand(
      PostChargeProductRequest postChargeProductRequest);
}
