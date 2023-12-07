package com.lipalater.loan.web.organization;

import com.lipalater.loan.api.version.ApiVersion;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Payment Type", description = "This defines the payment type")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/paymentTypes")
public class PaymentTypeController {

}
