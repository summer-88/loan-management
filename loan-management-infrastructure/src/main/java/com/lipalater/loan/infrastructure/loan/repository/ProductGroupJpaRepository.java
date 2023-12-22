package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.dto.loan.enums.GroupType;
import com.lipalater.loan.infrastructure.loan.entity.ProductGroupEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductGroupJpaRepository extends JpaRepository<ProductGroupEntity, Long> {

  Optional<ProductGroupEntity> findByNameIgnoreCase(String name);

  List<ProductGroupEntity> findByParentIdIsNull();

  List<ProductGroupEntity> findByParentIdIsNullAndType(GroupType type);

  boolean existsByParentId(Long parentId);
}
