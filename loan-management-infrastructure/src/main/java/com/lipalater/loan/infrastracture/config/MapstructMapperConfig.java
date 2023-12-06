package com.lipalater.loan.infrastracture.config;

import com.lipalater.loan.infrastracture.common.mapper.OfficeExpansionMapper;
import org.mapstruct.Builder;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.MapperConfig;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@MapperConfig(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR, builder = @Builder(disableBuilder = true), uses = {
    OfficeExpansionMapper.class}, injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public class MapstructMapperConfig {

}
