package com.lipalater.loan.infrastracture.loan.repository;

import com.lipalater.loan.domain.loan.enums.GroupType;
import com.lipalater.loan.infrastracture.loan.entity.ProductGroupEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductGroupJpaRepository extends JpaRepository<ProductGroupEntity, Long> {

  Optional<ProductGroupEntity> findByNameIgnoreCase(String name);

  List<ProductGroupEntity> findByParentIdIsNull();

  List<ProductGroupEntity> findByParentIdIsNullAndType(GroupType type);

  boolean existsByParentId(Long parentId);
}
