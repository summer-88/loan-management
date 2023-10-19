package com.lipalater.loan.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lipalater.loan.security.model.Authority;

/**
 * Spring Data JPA repository for the {@link Authority} entity.
 */
public interface AuthorityRepository extends JpaRepository<Authority, String> {
}
