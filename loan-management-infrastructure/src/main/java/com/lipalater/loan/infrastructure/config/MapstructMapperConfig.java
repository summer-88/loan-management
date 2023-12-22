package com.lipalater.loan.infrastructure.config;

import com.lipalater.loan.infrastructure.common.mapper.OfficeExpansionMapper;
import org.mapstruct.Builder;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.MapperConfig;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@MapperConfig(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR, builder = @Builder(disableBuilder = true), uses = {
    OfficeExpansionMapper.class}, injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public class MapstructMapperConfig {

}
