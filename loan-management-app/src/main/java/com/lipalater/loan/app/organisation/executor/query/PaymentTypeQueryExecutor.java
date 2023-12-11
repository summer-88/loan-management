package com.lipalater.loan.app.organisation.executor.query;

import com.lipalater.loan.domain.organisation.handler.PaymentTypeQueryHandler;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentTypeQueryExecutor {

  private final PaymentTypeQueryHandler paymentTypeQueryHandler;

  public PaymentType execute(Long id) {
    return paymentTypeQueryHandler.findById(id);
  }

  public List<PaymentType> list() {
    return paymentTypeQueryHandler.findList();
  }
}
