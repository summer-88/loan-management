package com.lipalater.loan.infrastructure.accounting.mapper;

import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.mapper.ChargeProductMapper;
import com.lipalater.loan.infrastructure.organisation.mapper.PaymentTypeMapper;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class, uses = {GLAccountMapper.class,
    PaymentTypeMapper.class, ChargeProductMapper.class})
public interface ProductToGLAccountMappingMapper {

}
