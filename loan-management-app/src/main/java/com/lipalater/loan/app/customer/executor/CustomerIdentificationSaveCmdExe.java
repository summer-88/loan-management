package com.lipalater.loan.app.customer.executor;

import com.lipalater.loan.domain.customer.model.CustomerIdentification;
import com.lipalater.loan.domain.customer.repository.CustomerBlacklistRepository;
import com.lipalater.loan.domain.customer.repository.CustomerIdentificationRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.dto.customer.identification.CustomerIdentificationSaveCmd;
import com.lipalater.loan.infrastructure.customer.mapper.CustomerIdentificationMapper;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class CustomerIdentificationSaveCmdExe {

  private final CustomerIdentificationRepository customerIdentificationRepository;

  private final CustomerBlacklistRepository customerBlacklistRepository;

  private final CustomerIdentificationMapper customerIdentificationMapper;

  public CustomerIdentification execute(
      CustomerIdentificationSaveCmd customerIdentificationSaveCmd) {
    CustomerIdentification customerIdentification = customerIdentificationRepository.findByCustomerIdAndType(
        customerIdentificationSaveCmd.getCustomerId(),
        customerIdentificationSaveCmd.getIdentifierType());
    Assert.isTrue(customerIdentification == null,
        "The customer already has this identification type");

    customerIdentification = customerIdentificationRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(
        customerIdentificationSaveCmd.getIdentifierType(),
        customerIdentificationSaveCmd.getDocumentKey());
    Assert.isTrue(customerIdentification == null, "The type value has already been taken");

    Optional.ofNullable(customerBlacklistRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(
            customerIdentificationSaveCmd.getIdentifierType(),
            customerIdentificationSaveCmd.getDocumentKey()))
        .ifPresent(c -> {
          throw new BizException("This identifier is in the blacklist");
        });

    return customerIdentificationRepository.save(
        customerIdentificationMapper.cmdToDomain(customerIdentificationSaveCmd));
  }
}
