package com.lipalater.loan.web.organization;

import com.lipalater.loan.api.loan.PaymentTypeService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.paymenttype.PaymentTypeAddCmd;
import com.lipalater.loan.dto.loan.paymenttype.PaymentTypeDTO;
import com.lipalater.loan.dto.loan.paymenttype.PaymentTypeSaveCmd;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.shared.Update;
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

  @PostMapping(value = "")
  @Operation(summary = "addPaymentType")
  public SingleResponse<Result> addPaymentType(
      @RequestBody @Validated PaymentTypeAddCmd paymentTypeAddCmd) {
    return paymentTypeService.savePaymentType(paymentTypeAddCmd);
  }

  @PutMapping(value = "")
  @Operation(summary = "editPaymentType")
  public SingleResponse<Result> editPaymentType(
      @RequestBody @Validated({Update.class}) PaymentTypeSaveCmd paymentTypeSaveCmd) {
    return paymentTypeService.savePaymentType(paymentTypeSaveCmd);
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
