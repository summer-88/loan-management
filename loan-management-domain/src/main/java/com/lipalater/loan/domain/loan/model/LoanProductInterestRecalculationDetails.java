/**
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements. See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership. The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.dto.loan.product.PostLoanProductsRequest;
import com.lipalater.loan.dto.loan.product.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.loan.product.enums.LoanPreClosureInterestCalculationStrategy;
import com.lipalater.loan.dto.loan.product.enums.LoanRescheduleStrategyMethod;
import com.lipalater.loan.dto.loan.product.enums.RecalculationFrequencyType;
import java.io.Serial;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Entity for capturing interest recalculation settings
 *
 * @author conflux
 */
@Getter
@Setter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class LoanProductInterestRecalculationDetails extends BaseModel {

    @Serial
    private static final long serialVersionUID = -1791769519134515159L;

    private LoanProduct loanProduct;

    /**
     * {@link InterestRecalculationCompoundingMethod}
     */
    private InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod;

    /**
     * {@link LoanRescheduleStrategyMethod}
     */
    private LoanRescheduleStrategyMethod rescheduleStrategyMethod;

    private RecalculationFrequencyType restFrequencyType;

    private Integer restInterval;

    private Integer restFrequencyNthDay;

    private Integer restFrequencyWeekday;

    private Integer restFrequencyOnDay;

    private RecalculationFrequencyType compoundingFrequencyType;

    private Integer compoundingInterval;

    private Integer compoundingFrequencyNthDay;

    private Integer compoundingFrequencyWeekday;

    private Integer compoundingFrequencyOnDay;

    private boolean isArrearsBasedOnOriginalSchedule;

    private LoanPreClosureInterestCalculationStrategy preClosureInterestCalculationStrategy;

    private Boolean isCompoundingToBePostedAsTransaction;

    private Boolean allowCompoundingOnEod;


    public static LoanProductInterestRecalculationDetails createFrom(final PostLoanProductsRequest postLoanProductsRequest) {

        final InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod = postLoanProductsRequest.getInterestRecalculationCompoundingMethod();

        final LoanRescheduleStrategyMethod loanRescheduleStrategyMethod = postLoanProductsRequest.getRescheduleStrategyMethod();

        final RecalculationFrequencyType frequencyType = postLoanProductsRequest.getRecalculationRestFrequencyType();
        final Integer recurrenceOnNthDay = postLoanProductsRequest.getRecalculationRestFrequencyNthDayType();
        final Integer recurrenceOnDay = postLoanProductsRequest.getRecalculationRestFrequencyOnDayType();
        final Integer recurrenceOnWeekday = postLoanProductsRequest.getRecalculationRestFrequencyDayOfWeekType();
        Integer recurrenceInterval = postLoanProductsRequest.getRecalculationRestFrequencyInterval();
        final boolean isArrearsBasedOnOriginalSchedule = postLoanProductsRequest.getIsArrearsBasedOnOriginalSchedule();

        if (frequencyType.isSameAsRepayment()) {
            recurrenceInterval = 0;
        }

        Integer compoundingInterval = null;
        Integer compoundingRecurrenceOnNthDay = null;
        Integer compoundingRecurrenceOnDay = null;
        Integer compoundingRecurrenceOnWeekday = null;
        boolean allowCompoundingOnEod = false;
        RecalculationFrequencyType compoundingFrequencyType = postLoanProductsRequest.getRecalculationCompoundingFrequencyType();
        if (interestRecalculationCompoundingMethod.isCompoundingEnabled()) {
            compoundingInterval = postLoanProductsRequest.getRecalculationCompoundingFrequencyInterval();

            if (compoundingFrequencyType.isSameAsRepayment()) {
                recurrenceInterval = 0;
            }
            compoundingRecurrenceOnNthDay = postLoanProductsRequest.getRecalculationCompoundingFrequencyNthDayType();
            compoundingRecurrenceOnDay = postLoanProductsRequest.getRecalculationCompoundingFrequencyOnDayType();
            compoundingRecurrenceOnWeekday = postLoanProductsRequest.getRecalculationCompoundingFrequencyDayOfWeekType();
            if (!compoundingFrequencyType.isDaily()) {
                allowCompoundingOnEod = postLoanProductsRequest.getAllowCompoundingOnEod();
            }
        }

        LoanPreClosureInterestCalculationStrategy preCloseInterestCalculationStrategy = postLoanProductsRequest.getPreClosureInterestCalculationStrategy();
        if (preCloseInterestCalculationStrategy == null) {
            preCloseInterestCalculationStrategy = LoanPreClosureInterestCalculationStrategy.TILL_PRE_CLOSURE_DATE;
        }

        final boolean isCompoundingToBePostedAsTransaction = postLoanProductsRequest.getIsCompoundingToBePostedAsTransaction();

        return new LoanProductInterestRecalculationDetails(interestRecalculationCompoundingMethod, loanRescheduleStrategyMethod,
            frequencyType, recurrenceInterval, recurrenceOnNthDay, recurrenceOnDay, recurrenceOnWeekday,
            compoundingFrequencyType, compoundingInterval, compoundingRecurrenceOnNthDay, compoundingRecurrenceOnDay,
            compoundingRecurrenceOnWeekday, isArrearsBasedOnOriginalSchedule, preCloseInterestCalculationStrategy,
            isCompoundingToBePostedAsTransaction, allowCompoundingOnEod);
    }

    private LoanProductInterestRecalculationDetails(final InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod,
        final LoanRescheduleStrategyMethod rescheduleStrategyMethod, final RecalculationFrequencyType restFrequencyType, final Integer restInterval,
        final Integer restFrequencyNthDay, final Integer restFrequencyOnDay, final Integer restFrequencyWeekday,
        RecalculationFrequencyType compoundingFrequencyType, Integer compoundingInterval, final Integer compoundingFrequencyNthDay,
        final Integer compoundingFrequencyOnDay, final Integer compoundingFrequencyWeekday,
        final boolean isArrearsBasedOnOriginalSchedule, final LoanPreClosureInterestCalculationStrategy preCloseInterestCalculationStrategy,
        final boolean isCompoundingToBePostedAsTransaction, final boolean allowCompoundingOnEod) {
        this.interestRecalculationCompoundingMethod = interestRecalculationCompoundingMethod;
        this.rescheduleStrategyMethod = rescheduleStrategyMethod;
        this.restFrequencyType = restFrequencyType;
        this.restInterval = restInterval;
        this.restFrequencyNthDay = restFrequencyNthDay;
        this.restFrequencyOnDay = restFrequencyOnDay;
        this.restFrequencyWeekday = restFrequencyWeekday;
        this.compoundingFrequencyType = compoundingFrequencyType;
        this.compoundingInterval = compoundingInterval;
        this.compoundingFrequencyNthDay = compoundingFrequencyNthDay;
        this.compoundingFrequencyOnDay = compoundingFrequencyOnDay;
        this.compoundingFrequencyWeekday = compoundingFrequencyWeekday;
        this.isArrearsBasedOnOriginalSchedule = isArrearsBasedOnOriginalSchedule;
        this.preClosureInterestCalculationStrategy = preCloseInterestCalculationStrategy;
        this.isCompoundingToBePostedAsTransaction = isCompoundingToBePostedAsTransaction;
        this.allowCompoundingOnEod = allowCompoundingOnEod;
    }

    public void updateProduct(final LoanProduct loanProduct) {
        this.loanProduct = loanProduct;
    }

    public boolean isArrearsBasedOnOriginalSchedule() {
        return this.isArrearsBasedOnOriginalSchedule;
    }

    public Boolean allowCompoundingOnEod() {
        return this.allowCompoundingOnEod;
    }
}
