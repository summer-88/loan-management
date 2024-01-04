/**
 * Licensed to the Apache Software Foundation (ASF) under one or more contributor license
 * agreements. See the NOTICE file distributed with this work for additional information regarding
 * copyright ownership. The ASF licenses this file to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance with the License. You may obtain a
 * copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software distributed under the License
 * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
 * or implied. See the License for the specific language governing permissions and limitations under
 * the License.
 */
package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.dto.loan.product.PostLoanProductsRequest;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


/**
 * Entity for capturing interest recalculation settings
 *
 * @author conflux
 */
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class LoanProductGuaranteeDetails extends BaseModel {

  @Serial
  private static final long serialVersionUID = -5342232667015362534L;

  private LoanProduct loanProduct;

  private BigDecimal mandatoryGuarantee;

  private BigDecimal minimumGuaranteeFromOwnFunds;

  private BigDecimal minimumGuaranteeFromGuarantor;

  private LoanProductGuaranteeDetails(final BigDecimal mandatoryGuarantee,
      final BigDecimal minimumGuaranteeFromOwnFunds,
      final BigDecimal minimumGuaranteeFromGuarantor) {
    this.mandatoryGuarantee = mandatoryGuarantee;
    this.minimumGuaranteeFromGuarantor = minimumGuaranteeFromGuarantor;
    this.minimumGuaranteeFromOwnFunds = minimumGuaranteeFromOwnFunds;
  }

  public static LoanProductGuaranteeDetails createFrom(
      final PostLoanProductsRequest postLoanProductsRequest) {

    final BigDecimal mandatoryGuarantee = postLoanProductsRequest.getMandatoryGuarantee();
    final BigDecimal minimumGuaranteeFromGuarantor = postLoanProductsRequest.getMinimumGuaranteeFromGuarantor();
    final BigDecimal minimumGuaranteeFromOwnFunds = postLoanProductsRequest.getMinimumGuaranteeFromOwnFunds();

    return new LoanProductGuaranteeDetails(mandatoryGuarantee, minimumGuaranteeFromOwnFunds,
        minimumGuaranteeFromGuarantor);
  }

  public void updateProduct(final LoanProduct loanProduct) {
    this.loanProduct = loanProduct;
  }

}
