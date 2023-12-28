package com.lipalater.loan.app.organisation.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.organisation.command.UpdateSelectedCurrenciesCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.util.HashSet;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CURRENCY, action = ActionName.UPDATE)
public class UpdateSelectedCurrenciesCommandHandler implements
    CommandSourceHandler<UpdateSelectedCurrenciesCommand, String []> {

  private final CurrencyRepository currencyRepository;

  @Override
  public SingleResponse<String []> processCommand(UpdateSelectedCurrenciesCommand command) {
    String[] currencyCodes = command.getPutCurrenciesRequest().getCurrencies();
    Set<Currency> selectedCurrencies = new HashSet<>();
    Set<String> selectedCurrencyCodes = new HashSet<>();
    for (String currencyCode : currencyCodes) {
      Currency currency = currencyRepository.findAllByCode(currencyCode)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CURRENCY, currencyCode));
      selectedCurrencies.add(currency);
      selectedCurrencyCodes.add(currencyCode);
    }
    currencyRepository.saveSelected(selectedCurrencies);

    return SingleResponse.of(selectedCurrencyCodes.toArray(new String[0]));
  }
}
