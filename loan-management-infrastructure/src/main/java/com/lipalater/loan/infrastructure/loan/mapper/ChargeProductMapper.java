package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.dto.loan.charge.ChargeProductDto;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.ChargeProductEntity;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class)
public interface ChargeProductMapper {

  ChargeProduct toDomain(ChargeProductEntity chargeProductEntity);

  List<ChargeProduct> toDomainList(List<ChargeProductEntity> chargeProductEntities);

  ChargeProductEntity toEntity(ChargeProduct chargeProduct);

  List<ChargeProductEntity> toEntityList(List<ChargeProduct> chargeProducts);

  void updateDomain(ChargeProductEntity chargeProductEntity,
      @MappingTarget ChargeProduct chargeProduct);

  ChargeProductDto domainToDto(ChargeProduct chargeProduct);

  List<ChargeProductDto> domainToDtoList(List<ChargeProduct> chargeProductList);

}
