package com.lipalater.loan.web.loan;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.loan.ProductGroupService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.product.group.PostProductGroupRequest;
import com.lipalater.loan.dto.product.group.ProductGroupDTO;
import com.lipalater.loan.dto.product.group.ProductGroupListQry;
import com.lipalater.loan.dto.product.group.PutProductGroupRequest;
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

@Tag(name = "Product Groups", description = "Product Groups are used to group products together. Product Groups are then assigned to products.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/productgroup")
public class ProductGroupController {

  private final ProductGroupService productGroupService;

  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "createProductGroup")
  public SingleResponse<Result> createProductGroup(
      @RequestBody @Validated PostProductGroupRequest postProductGroupRequest) {
    return productGroupService.createProductGroup(postProductGroupRequest);
  }

  @PutMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  @Operation(summary = "updateProductGroup")
  public SingleResponse<Result> updateProductGroup(@PathVariable("id") Long id,
      @RequestBody @Validated PutProductGroupRequest putProductGroupRequest) {
    return productGroupService.updateProductGroup(id, putProductGroupRequest);
  }

  @GetMapping(value = "/{id}")
  @Operation(summary = "getProductGroupDetail")
  public SingleResponse<ProductGroupDTO> getProductGroupDetail(@PathVariable("id") Long id) {
    return productGroupService.findProductGroupById(id);
  }

  @GetMapping(value = "/list")
  @Operation(summary = "getProductGroupList")
  public MultiResponse<ProductGroupDTO> getProductGroupList(
      ProductGroupListQry productGroupListQry) {
    return productGroupService.list(productGroupListQry);
  }

  @DeleteMapping(value = "/{id}")
  @Operation(summary = "deleteProductGroup")
  public SingleResponse<Result> deleteProductGroup(@PathVariable("id") Long id) {
    return productGroupService.delete(id);
  }
}
