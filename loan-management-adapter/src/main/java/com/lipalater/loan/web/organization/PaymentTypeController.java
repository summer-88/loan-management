package com.lipalater.loan.web.organization;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.loan.PaymentTypeService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.paymenttype.PaymentTypeDTO;
import com.lipalater.loan.dto.loan.paymenttype.PostPaymentTypeRequest;
import com.lipalater.loan.dto.loan.paymenttype.PutPaymentTypeRequest;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Payment Types", description = "This defines the payment type")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/paymenttype")
public class PaymentTypeController {

  private final PaymentTypeService paymentTypeService;

  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "createPaymentType")
  public SingleResponse<Result> createPaymentType(
      @RequestBody @Validated PostPaymentTypeRequest postPaymentTypeRequest) {
    return paymentTypeService.createPaymentType(postPaymentTypeRequest);
  }

  @PutMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "updatePaymentType")
  public SingleResponse<Result> updatePaymentType(@PathVariable("id") Long id,
      @RequestBody @Validated PutPaymentTypeRequest putPaymentTypeRequest) {
    return paymentTypeService.updatePaymentType(id, putPaymentTypeRequest);
  }

  @GetMapping(value = "/{id}")
  @Operation(summary = "getPaymentTypeDetail")
  public SingleResponse<PaymentTypeDTO> getPaymentTypeDetail(@PathVariable("id") Long id) {
    return paymentTypeService.findById(id);
  }

  @GetMapping(value = "/list")
  @Operation(summary = "getPaymentTypeList")
  public MultiResponse<PaymentTypeDTO> getPaymentTypeList() {
    return paymentTypeService.list();
  }

  @DeleteMapping(value = "/{id}")
  @Operation(summary = "deletePaymentType")
  public SingleResponse<Result> deletePaymentType(@PathVariable("id") Long id) {
    return paymentTypeService.delete(id);
  }
}
