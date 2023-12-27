package com.lipalater.loan.app.loan.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.command.LoanChargeProductCreateCommand;
import com.lipalater.loan.domain.loan.model.LoanChargeProduct;
import com.lipalater.loan.domain.loan.repository.LoanChargeProductRepository;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN_CHARGE_PRODUCT, action = ActionName.CREATE)
public class CreateLoanChargeProductCommandHandler implements
    CommandSourceHandler<LoanChargeProductCreateCommand, Result> {

  private final LoanChargeProductRepository loanChargeProductRepository;

  private final CurrencyRepository currencyRepository;

  @Override
  public SingleResponse<Result> processCommand(LoanChargeProductCreateCommand cmd) {
    String currencyCode = cmd.getCurrencyCode();
    Currency currency = currencyRepository.findByCode(currencyCode)
        .orElseThrow(() -> new IllegalArgumentException("Currency not found"));
    LoanChargeProduct loanChargeProduct = LoanChargeProduct.loanChargeProduct(cmd.getName(),
        cmd.getAmount(), currency, cmd.getChargeAppliesTo(), cmd.getChargeTimeType(),
        cmd.getChargeCalculationType(),
        cmd.getChargePaymentMode(), cmd.isActive(), cmd.isPenalty(), false);
    loanChargeProduct = loanChargeProductRepository.save(loanChargeProduct);
    return SingleResponse.of(Result.builder().resourceId(loanChargeProduct.getId()).build());
  }


}
