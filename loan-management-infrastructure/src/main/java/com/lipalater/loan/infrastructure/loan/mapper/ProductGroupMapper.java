package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.dto.product.group.PostProductGroupRequest;
import com.lipalater.loan.dto.product.group.ProductGroupDTO;
import com.lipalater.loan.dto.product.group.PutProductGroupRequest;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapstructMapperConfig.class)
public interface ProductGroupMapper {

  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "parent", ignore = true)
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "hierarchy", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "children", ignore = true)
  ProductGroup postRequestToDomain(PostProductGroupRequest request);

  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "parent", ignore = true)
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "hierarchy", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "children", ignore = true)
  ProductGroup putRequestToDomain(PutProductGroupRequest request);

  @Mapping(target = "parentName", source = "parent.name")
  @Mapping(target = "parentId", source = "parent.id")
  ProductGroupDTO toDTO(ProductGroup productGroup);

  List<ProductGroupDTO> toDTOList(List<ProductGroup> productGroupList);
}
