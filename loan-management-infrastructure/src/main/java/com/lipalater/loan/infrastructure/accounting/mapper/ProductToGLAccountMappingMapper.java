package com.lipalater.loan.infrastructure.accounting.mapper;

import com.lipalater.loan.domain.accounting.model.ProductToGLAccountMapping;
import com.lipalater.loan.infrastructure.accounting.entity.ProductToGLAccountMappingEntity;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.mapper.ChargeProductMapper;
import com.lipalater.loan.infrastructure.organisation.mapper.PaymentTypeMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class, uses = {GLAccountMapper.class,
    PaymentTypeMapper.class, ChargeProductMapper.class})
public interface ProductToGLAccountMappingMapper {

  @Mapping(target = "glAccount", ignore = true)
  void updateDomain(ProductToGLAccountMappingEntity productToGLAccountMappingEntity,
      @MappingTarget ProductToGLAccountMapping productToGLAccountMapping);
  
  @Mapping(target = "glAccount", ignore = true)
  ProductToGLAccountMappingEntity toEntity(ProductToGLAccountMapping productToGLAccountMapping);

  @Mapping(target = "glAccount", ignore = true)
  ProductToGLAccountMapping toDomain(
      ProductToGLAccountMappingEntity productToGLAccountMappingEntity);
}
