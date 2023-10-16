package com.lipalater.loan.infrastracture.organisation;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.gateway.OfficeGateway;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.infrastracture.organisation.entity.OfficeEntity;
import com.lipalater.loan.infrastracture.organisation.mapper.OfficeMapper;
import com.lipalater.loan.infrastracture.organisation.repository.OfficeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class OfficeGatewayImpl implements OfficeGateway {

    private final OfficeRepository officeRepository;

    private final OfficeMapper officeMapper;

    @Override
    public Office getById(Integer officeId) {
        OfficeEntity officeEntity = officeRepository.findById(officeId).orElseThrow(ExceptionFactory::dataNotExistException);
        return officeMapper.toDomain(officeEntity);
    }
}
