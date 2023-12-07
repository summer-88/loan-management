package com.lipalater.loan.web.organization;

import com.lipalater.loan.api.version.ApiVersion;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Currencies", description = "Application related configuration around viewing/updating the currencies permitted for use within the MFI.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/currencies")
public class CurrencyController {

}
