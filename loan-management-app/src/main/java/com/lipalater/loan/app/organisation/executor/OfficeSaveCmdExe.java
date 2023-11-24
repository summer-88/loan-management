package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.app.DataValidator;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.organization.office.OfficeSaveCmd;
import com.lipalater.loan.infrastracture.organisation.mapper.OfficeMapper;
import io.vavr.control.Either;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class OfficeSaveCmdExe {

  private final OfficeRepository officeRepository;

  private final OfficeMapper officeMapper;

  public Office execute(OfficeSaveCmd officeSaveCmd) {
    DataValidator dataValidator;

    if (officeSaveCmd.getId() == null) {
      dataValidator = DataValidator
          .forData(officeSaveCmd)
          .addValidator(
              office -> officeRepository.findByName(office.getName()).isEmpty() ? Either.left(
                  Boolean.TRUE) : Either.right("Name already exists"))
      ;
    } else {
      dataValidator = DataValidator
          .forData(officeSaveCmd)
          .addValidator(o -> {
            Office office = officeRepository.find(o.getId()).orElse(null);

            if (office == null) {
              return Either.right("Office does not exist");
            }

            if (!o.getName().equalsIgnoreCase(office.getName())) {
              Office officeExist = officeRepository.findByName(o.getName()).orElse(null);
              if (officeExist != null) {
                return Either.right("Office name already exists");
              }
            }

            return Either.left(Boolean.TRUE);
          })
      ;
    }

    Assert.isTrue(dataValidator.validateData(), dataValidator.getErrorMessage());

    return officeRepository.save(officeMapper.cmdToDomain(officeSaveCmd));
  }
}
