package com.lipalater.loan.web.accounting;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.accounting.JournalEntryService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.accounting.journal.JournalEntryDTO;
import com.lipalater.loan.dto.accounting.journal.JournalEntryListQry;
import com.lipalater.loan.dto.accounting.journal.JournalEntryReversalCommand;
import com.lipalater.loan.dto.accounting.journal.JournalEntrySaveCommand;
import com.lipalater.loan.dto.accounting.journal.JournalResultDTO;
import com.lipalater.loan.dto.accounting.journal.OpeningBalanceDTO;
import com.lipalater.loan.dto.accounting.journal.PostJournalEntryRequest;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Journal Entries", description = """
    A journal entry refers to the logging of transactions against general ledger accounts. A journal entry may consist of several line items, each of which is either a "debit" or a "credit". The total amount of the debits must equal the total amount of the credits or the journal entry is said to be "unbalanced".
    A journal entry directly changes the account balances on the general ledger.
    """)
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/journalentries")
public class JournalEntryController {

  private final JournalEntryService journalEntryService;

  @Operation(summary = "Create \"Balanced\" Journal Entries", description = """
      Note: A Balanced (simple) Journal entry would have at least one "Debit" and one "Credit" entry whose amounts are equal.
      Compound Journal entries may have "n" debits and "m" credits where both "m" and "n" are greater than 0, and the net sum of all debits and credits is equal.
      """)
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<JournalResultDTO> createGLJournalEntry(
      @RequestBody @Validated PostJournalEntryRequest postJournalEntryRequest) {
    return journalEntryService.createGLJournalEntry(postJournalEntryRequest);
  }

  @Operation(summary = "Retrieve a single Entry")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<JournalEntryDTO> retrieveJournalEntry(@PathVariable("id") Long id) {
    return journalEntryService.retrieveJournalEntry(id);
  }

  @Operation(summary = "List Journal Entries")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(produces = APPLICATION_JSON_VALUE)
  public PageResponse<JournalEntryDTO> retrieveAllJournalEntry(
      JournalEntryListQry journalEntryListQry) {
    return journalEntryService.retrieveAllJournalEntry(journalEntryListQry);
  }

  @Operation(summary = "Create \"Reversal\" Journal Entries")
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(value = "/reversal", produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<JournalResultDTO> createReversalJournalEntry(
      @RequestBody @Validated JournalEntryReversalCommand journalEntryReversalCommand) {
    return journalEntryService.saveReversalJournalEntry(journalEntryReversalCommand);
  }

  @Operation(summary = "Define Opening Balance")
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(value = "/openingBalance", produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<JournalResultDTO> defineOpeningBalance(
      @RequestBody @Validated JournalEntrySaveCommand journalEntrySaveCommand) {
    return journalEntryService.defineOpeningBalance(journalEntrySaveCommand);
  }

  @Operation(summary = "Retrieve Opening Balance")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/openingBalance", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<OpeningBalanceDTO> retrieveOpeningBalance(
      @RequestParam("officeId") @NotNull Long officeId,
      @RequestParam("currencyCode") @Nullable String currencyCode) {
    return journalEntryService.retrieveOpeningBalance(officeId, currencyCode);
  }
}
