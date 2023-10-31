package com.lipalater.loan.infrastracture.organisation;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.infrastracture.organisation.entity.OfficeEntity;
import com.lipalater.loan.infrastracture.organisation.mapper.OfficeMapper;
import com.lipalater.loan.infrastracture.organisation.repository.OfficeJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class OfficeRepositoryImpl implements OfficeRepository {

    private final OfficeJpaRepository officeJpaRepository;

    private final OfficeMapper officeMapper;

    @Override
    public Office save(Office office) {
        OfficeEntity parentOffice = officeJpaRepository.findById(office.getParentId())
                .orElseThrow(() -> ExceptionFactory.notFound("Office", office.getParentId()));
        OfficeEntity entity = officeMapper.toEntity(office);
        entity.setParent(parentOffice);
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
}
