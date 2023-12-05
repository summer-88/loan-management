package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.loan.group.ProductGroupDTO;
import com.lipalater.loan.dto.loan.group.ProductGroupSaveCmd;
import com.lipalater.loan.infrastracture.common.mapper.BaseMapper;
import com.lipalater.loan.infrastracture.loan.entity.ProductGroupEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class ProductGroupMapper extends
    BaseMapper<ProductGroup, ProductGroupDTO, ProductGroupEntity> {

  @Mapping(target = "type", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.GroupType.class, productGroupSaveCmd.getType()))")
  public abstract ProductGroup cmdToDomain(ProductGroupSaveCmd productGroupSaveCmd);

  @Override
  @Named("toDTO")
  @Mapping(target = "type", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(productGroup.getType()))")
  public abstract ProductGroupDTO toDTO(ProductGroup productGroup);

  @Override
  @Named("toDomain")
  @Mapping(target = "parentId", source = "parent.id")
  @Mapping(target = "parentName", source = "parent.name")
  public abstract ProductGroup toDomain(ProductGroupEntity entity);

  @Override
  @Named("toEntity")
  @Mapping(target = "parent", expression = "java(mapParent(domain.getParentId()))")
  public abstract ProductGroupEntity toEntity(ProductGroup domain);

  protected ProductGroupEntity mapParent(Long parentId) {
    if (parentId != null) {
      ProductGroupEntity parentEntity = new ProductGroupEntity();
      parentEntity.setId(parentId);
      return parentEntity;
    }
    return null;
  }
}
