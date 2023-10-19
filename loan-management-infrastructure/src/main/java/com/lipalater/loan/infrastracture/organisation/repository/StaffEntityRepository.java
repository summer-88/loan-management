package com.lipalater.loan.infrastracture.organisation.repository;

import com.lipalater.loan.infrastracture.organisation.entity.StaffEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StaffEntityRepository extends JpaRepository<StaffEntity, Integer> {
}