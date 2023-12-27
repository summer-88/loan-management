package com.lipalater.loan.api.organization;

import com.lipalater.loan.dto.organization.currency.GetCurrenciesResponse;
import com.lipalater.loan.dto.organization.currency.PutCurrenciesRequest;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface CurrencyService {

  SingleResponse<GetCurrenciesResponse> getCurrencies();

  SingleResponse<String []> updateCurrencies(PutCurrenciesRequest putCurrenciesRequest);

}
