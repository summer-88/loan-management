package com.lipalater.loan.domain.accounting.service;

import java.util.Map;

public interface JournalEntryWritePlatformService {

    void createJournalEntriesForLoan(Map<String, Object> accountingBridgeData);

}
