package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.loan.group.PostProductGroupRequest;
import com.lipalater.loan.dto.loan.group.ProductGroupDTO;
import com.lipalater.loan.dto.loan.group.ProductGroupSaveCmd;
import com.lipalater.loan.dto.loan.group.PutProductGroupRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import com.lipalater.loan.infrastructure.loan.entity.ProductGroupEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class ProductGroupMapper extends
    BaseMapper<ProductGroup, ProductGroupDTO, ProductGroupEntity, ProductGroupSaveCmd> {

  @Override
  @Named("toDomain")
  @Mapping(target = "parentId", source = "parent.id")
  @Mapping(target = "parentName", source = "parent.name")
  public abstract ProductGroup toDomain(ProductGroupEntity entity);

  @Override
  @Named("toEntity")
  @Mapping(target = "parent", expression = "java(com.lipalater.loan.infrastructure.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastructure.loan.entity.ProductGroupEntity.class, domain.getParentId()))")
  public abstract ProductGroupEntity toEntity(ProductGroup domain);

  public abstract ProductGroup postRequestToDomain(PostProductGroupRequest request);

  public abstract ProductGroup putRequestToDomain(PutProductGroupRequest request);
}
