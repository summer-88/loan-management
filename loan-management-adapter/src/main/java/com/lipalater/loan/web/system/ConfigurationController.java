package com.lipalater.loan.web.system;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.system.ConfigurationService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.configuration.ConfigurationDTO;
import com.lipalater.loan.dto.system.configuration.UpdateConfigurationCommand;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Global Configuration", description = """
    Global configuration related to set of supported enable/disable configurations:
    - maker-checker: defaults to false - if true, turns on maker-checker functionality.
    - reschedule-future-repayments: defaults to false - if true, reschedules repayments which fall on a non-working day to the configured repayment rescheduling rule.
    - allow-transactions-on-non_workingday: defaults to false - if true, allows transactions on non-working days.
    - reschedule-repayments-on-holidays: defaults to false - if true, reschedules repayments which fall on a non-working day to the defined reschedule date.
    - allow-transactions-on-holiday: defaults to false - if true, allows transactions on holidays.
    - savings-interest-posting-current-period-end: Set it at the database level before any savings interest is posted. When set as false (default), interest will be posted on the first date of the next period. If set as true, interest will be posted on the last date of the current period. There is no difference in the interest amount posted.
    - financial-year-beginning-month: Set it at the database level before any savings interest is posted. Allowed values are 1 - 12 (January - December). Interest posting periods are evaluated based on this configuration.
    - meetings-mandatory-for-jlg-loans: if set to true, enforces all JLG (Joint Liability Group) loans to follow a meeting schedule belonging to either the parent group or Center.
    """)
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/configurations")
public class ConfigurationController {

  private final ConfigurationService configurationService;

  @Operation(summary = "Update Global Configuration")
  @ApiResponse(responseCode = "200", description = "OK")
  @PutMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> updateConfiguration(@PathVariable("id") Long id,
      @RequestBody @Validated UpdateConfigurationCommand updateConfigurationCommand) {
    return configurationService.updateConfiguration(id, updateConfigurationCommand);
  }

  @Operation(summary = "Retrieve a Global Configuration")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<ConfigurationDTO> retrieveConfiguration(@PathVariable("id") Long id) {
    return configurationService.retrieveConfiguration(id);
  }

  @Operation(summary = "Retrieve Global Configurations")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(produces = APPLICATION_JSON_VALUE)
  public MultiResponse<ConfigurationDTO> retrieveConfigurations() {
    return configurationService.retrieveConfigurations();
  }
}
