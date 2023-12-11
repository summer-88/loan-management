package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.organisation.repository.PaymentTypeRepository;
import com.lipalater.loan.dto.loan.paymenttype.PaymentTypeSaveCmd;
import com.lipalater.loan.infrastracture.organisation.mapper.PaymentTypeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class PaymentTypeSaveCmdExe {

  private final PaymentTypeRepository paymentTypeRepository;

  private final PaymentTypeMapper paymentTypeMapper;

  public PaymentType execute(PaymentTypeSaveCmd paymentTypeSaveCmd) {
    PaymentType paymentType = paymentTypeRepository.findByNameIgnoreCase(
        paymentTypeSaveCmd.getName());

    if (paymentTypeSaveCmd.getId() == null) {
      Assert.isTrue(paymentType == null, "Payment type already exists");
    } else {
      PaymentType exist = paymentTypeRepository.find(paymentTypeSaveCmd.getId())
          .orElseThrow(() -> new NotFoundException("id not found"));
      Assert.isTrue(
          paymentType == null || paymentType.getId().equals(exist.getId()),
          "Payment type already exists");
    }

    return paymentTypeRepository.save(paymentTypeMapper.cmdToDomain(paymentTypeSaveCmd));
  }
}
