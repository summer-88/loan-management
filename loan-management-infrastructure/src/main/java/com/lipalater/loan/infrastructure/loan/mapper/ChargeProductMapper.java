package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.dto.product.charge.ChargeProductDto;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface ChargeProductMapper {

  ChargeProductDto domainToDto(ChargeProduct chargeProduct);

  List<ChargeProductDto> domainToDtoList(List<ChargeProduct> chargeProductList);

}
