package com.lipalater.loan.app.customer.executor;

import com.lipalater.loan.domain.customer.enums.IdentifierType;
import com.lipalater.loan.domain.customer.model.CustomerBlacklist;
import com.lipalater.loan.domain.customer.repository.CustomerBlacklistRepository;
import com.lipalater.loan.domain.customer.repository.CustomerIdentificationRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.shared.BaseEnum;
import com.lipalater.loan.dto.customer.blacklist.CustomerBlacklistSaveCmd;
import com.lipalater.loan.infrastracture.customer.mapper.CustomerBlacklistMapper;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class CustomerBlacklistSaveCmdExe {

  private final CustomerBlacklistRepository customerBlacklistRepository;

  private final CustomerIdentificationRepository customerIdentificationRepository;

  private final CustomerBlacklistMapper customerBlacklistMapper;

  public CustomerBlacklist execute(CustomerBlacklistSaveCmd customerBlacklistSaveCmd) {
    CustomerBlacklist customerBlacklist = customerBlacklistRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(
        BaseEnum.getEnumFromString(IdentifierType.class,
            customerBlacklistSaveCmd.getIdentifierType()),
        customerBlacklistSaveCmd.getDocumentKey());

    if (customerBlacklistSaveCmd.getId() == null) {
      Assert.isTrue(customerBlacklist == null, "The blacklist type value has already been taken");
    } else {
      CustomerBlacklist exist = customerBlacklistRepository.find(customerBlacklistSaveCmd.getId())
          .orElseThrow(() -> new NotFoundException("id not found"));
      Assert.isTrue(customerBlacklist == null || customerBlacklist.getId().equals(exist.getId()),
          "The blacklist type value has already been taken");
    }

    Optional.ofNullable(
        customerIdentificationRepository.findByIdentifierTypeAndDocumentKeyIgnoreCase(
            BaseEnum.getEnumFromString(IdentifierType.class,
                customerBlacklistSaveCmd.getIdentifierType()),
            customerBlacklistSaveCmd.getDocumentKey())).ifPresent(c -> {
      customerBlacklistSaveCmd.setCustomerId(c.getCustomerId());
      customerBlacklistSaveCmd.setDisplayName(c.getDisplayName());
    });

    return customerBlacklistRepository.save(
        customerBlacklistMapper.cmdToDomain(customerBlacklistSaveCmd));
  }
}
