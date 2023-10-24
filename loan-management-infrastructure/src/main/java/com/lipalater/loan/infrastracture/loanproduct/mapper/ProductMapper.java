package com.lipalater.loan.infrastracture.loanproduct.mapper;

import com.lipalater.loan.domain.loanproduct.model.Product;
import com.lipalater.loan.infrastracture.loanproduct.entity.ProductEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {

    @Named("toDomain")
    Product toDomain(ProductEntity productEntity);

    @IterableMapping(qualifiedByName = "toDomain")
    List<Product> toDomainList(List<ProductEntity> entities);

    ProductEntity toEntity(Product product);
}
