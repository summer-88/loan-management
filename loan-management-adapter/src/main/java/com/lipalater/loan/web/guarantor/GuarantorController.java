package com.lipalater.loan.web.guarantor;

import com.lipalater.loan.api.version.ApiVersion;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Guarantors", description = "Guarantors are used for loans.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/loans/{loanId}/guarantors")
public class GuarantorController {

}
