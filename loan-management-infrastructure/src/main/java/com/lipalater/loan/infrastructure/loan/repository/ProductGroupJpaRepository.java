package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.dto.loan.enums.GroupType;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductGroupJpaRepository extends JpaRepository<ProductGroup, Long> {

  Optional<ProductGroup> findByNameIgnoreCase(String name);

  List<ProductGroup> findByParentIdIsNull();

  List<ProductGroup> findByParentIdIsNullAndType(GroupType type);

  boolean existsByParentId(Long parentId);
}
