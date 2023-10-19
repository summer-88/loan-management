package com.lipalater.loan.infrastracture.organisation;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.infrastracture.organisation.entity.OfficeEntity;
import com.lipalater.loan.infrastracture.organisation.mapper.OfficeMapper;
import com.lipalater.loan.infrastracture.organisation.repository.OfficeEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class OfficeRepositoryImpl implements OfficeRepository {

    private final OfficeEntityRepository officeEntityRepository;

    private final OfficeMapper officeMapper;

    @Override
    public Office save(Office office) {
        OfficeEntity entity = officeMapper.toEntity(office);
        entity = officeEntityRepository.save(entity);
        return officeMapper.toDomain(entity);
    }

    @Override
    public Office find(Integer officeId) {
        OfficeEntity officeEntity = officeEntityRepository.findById(officeId).orElseThrow(ExceptionFactory::dataNotExistException);
        return officeMapper.toDomain(officeEntity);
    }

    @Override
    public void delete(Integer id) {
        officeEntityRepository.deleteById(id);
    }
}
