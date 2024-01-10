package com.lipalater.loan.app.organisation.service;

import com.lipalater.loan.api.organization.CurrencyService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.organisation.command.UpdateSelectedCurrenciesCommand;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import com.lipalater.loan.dto.organization.currency.GetCurrenciesResponse;
import com.lipalater.loan.dto.organization.currency.PutCurrenciesRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.organisation.mapper.CurrencyMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CurrencyServiceImpl implements CurrencyService {

  private final SynchronousCommandProcessingService<UpdateSelectedCurrenciesCommand, String[]> synchronousCommandProcessingService;
  private final CurrencyRepository currencyRepository;
  private final CurrencyMapper currencyMapper;

  @Override
  public SingleResponse<GetCurrenciesResponse> getCurrencies() {
    List<CurrencyDto> all = currencyRepository.findAll().stream().map(currencyMapper::toDto)
        .toList();
    List<CurrencyDto> selected = currencyRepository.findSelected().stream()
        .map(currencyMapper::toDto).toList();
    GetCurrenciesResponse getCurrenciesResponse = new GetCurrenciesResponse();
    getCurrenciesResponse.setCurrencyOptions(all);
    getCurrenciesResponse.setSelectedCurrencyOptions(selected);
    return SingleResponse.of(getCurrenciesResponse);
  }

  @Override
  public SingleResponse<String[]> updateCurrencies(PutCurrenciesRequest putCurrenciesRequest) {
    UpdateSelectedCurrenciesCommand command = new UpdateSelectedCurrenciesCommand(
        putCurrenciesRequest);
    return synchronousCommandProcessingService.processAndLogCommand(command);
  }
}
