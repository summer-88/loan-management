package com.lipalater.loan.domain.organisation.repository;

import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.Optional;

public interface OfficeRepository extends BaseRepository<Office, Integer> {

  Optional<Office> findByName(String name);
}
