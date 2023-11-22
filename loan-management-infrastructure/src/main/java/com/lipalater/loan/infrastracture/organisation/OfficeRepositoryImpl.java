package com.lipalater.loan.infrastracture.organisation;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.infrastracture.organisation.entity.OfficeEntity;
import com.lipalater.loan.infrastracture.organisation.mapper.OfficeMapper;
import com.lipalater.loan.infrastracture.organisation.repository.OfficeJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class OfficeRepositoryImpl implements OfficeRepository {

    private final OfficeJpaRepository officeJpaRepository;

    private final OfficeMapper officeMapper;

    @Override
    public Office save(Office office) {
        if (office.getParent() != null && office.getParent().getId() != null) {
            OfficeEntity officeEntity = officeJpaRepository.findById(office.getParent().getId()).orElseThrow(() -> ExceptionFactory.notFound("Office", office.getParent().getId()));
            office.setHierarchy(officeEntity.getHierarchy() + 1);
        } else {
            office.setHierarchy(1);
        }
        OfficeEntity entity = officeMapper.toEntity(office);
        entity = officeJpaRepository.save(entity);
        return officeMapper.toDomain(entity);
    }

    @Override
    public Optional<Office> find(Integer officeId) {
        return officeJpaRepository.findById(officeId).map(officeMapper::toDomain);
    }

    @Override
    public Integer delete(Integer id) {
        officeJpaRepository.deleteById(id);

        return id;
    }

    @Override
    public Optional<Office> findByName(String name) {
        return officeJpaRepository.findByNameIgnoreCase(name).map(officeMapper::toDomain);
    }
}
