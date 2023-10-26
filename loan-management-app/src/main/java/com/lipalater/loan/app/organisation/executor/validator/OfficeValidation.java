package com.lipalater.loan.app.organisation.executor.validator;

import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OfficeValidation {
    private final OfficeRepository officeRepository;

    public boolean validateOffice(Integer officeId) {
        return officeRepository.find(officeId).isPresent();
    }

}
