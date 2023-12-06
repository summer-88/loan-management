package com.lipalater.loan.app.customer.executor;

import com.lipalater.loan.domain.customer.enums.IdentifierType;
import com.lipalater.loan.domain.customer.model.CustomerIdentification;
import com.lipalater.loan.domain.customer.repository.CustomerIdentificationRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.shared.BaseEnum;
import com.lipalater.loan.dto.customer.identification.CustomerIdentificationSaveCmd;
import com.lipalater.loan.infrastracture.customer.mapper.CustomerIdentificationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class CustomerIdentificationSaveCmdExe {

  private final CustomerIdentificationRepository customerIdentificationRepository;

  private final CustomerIdentificationMapper customerIdentificationMapper;

  public CustomerIdentification execute(
      CustomerIdentificationSaveCmd customerIdentificationSaveCmd) {
    CustomerIdentification customerIdentification = customerIdentificationRepository.findByCustomerIdAndType(
        customerIdentificationSaveCmd.getCustomerId(),
        BaseEnum.getEnumFromString(IdentifierType.class,
            customerIdentificationSaveCmd.getIdentifierType()));
    Assert.isTrue(customerIdentification == null,
        "The customer already has this identification type");

    customerIdentification = customerIdentificationRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(
        BaseEnum.getEnumFromString(IdentifierType.class,
            customerIdentificationSaveCmd.getIdentifierType()),
        customerIdentificationSaveCmd.getDocumentKey());
    Assert.isTrue(customerIdentification == null, "The type value has already been taken");

    return customerIdentificationRepository.save(
        customerIdentificationMapper.cmdToDomain(customerIdentificationSaveCmd));
  }
}
