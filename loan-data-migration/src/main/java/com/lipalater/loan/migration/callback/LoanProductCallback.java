package com.lipalater.loan.migration.callback;

import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.dto.loan.product.enums.AccountingRuleType;
import com.lipalater.loan.infrastructure.loan.repository.LoanProductJpaRepository;
import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.LoanProductDTO;
import com.lipalater.loan.migration.dto.LoanProductDetailDTO;
import com.lipalater.loan.migration.retrofit.RetrofitService;
import com.lipalater.loan.migration.util.FastjsonUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Component
@DtoCallback(entity = "loanproduct")
@RequiredArgsConstructor
public class LoanProductCallback implements Callback<LoanProductDTO> {

    private final Logger logger = LoggerFactory.getLogger(LoanProductCallback.class);

    private final RetrofitService retrofitService;

    private final LoanProductJpaRepository loanProductJpaRepository;

    @Override
    public void process(List<LoanProductDTO> data) {
        logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));

        for (LoanProductDTO datum : data) {
            String json = retrofitService.queryLoanProductDetail(datum.getId());
            LoanProductDetailDTO dto = FastjsonUtil.json2bean(json, LoanProductDetailDTO.class);
            LoanProduct loanProduct = new LoanProduct();
            loanProduct.setId(( long ) dto.getId());
            loanProduct.setName(dto.getName());
            loanProduct.setDescription(dto.getDescription());
            loanProduct.setShortName(dto.getShortName());
            loanProduct.setCanUseForTopUp(dto.isCanUseForTopup());
            loanProduct.setHoldGuaranteeFunds(dto.isHoldGuaranteeFunds());
            loanProduct.setInstallmentAmountInMultiplesOf(dto.getInstallmentAmountInMultiplesOf());
            loanProduct.setUseBorrowerCycle(dto.isUseBorrowerCycle());
            loanProduct.setAccountingRule(AccountingRuleType.fromInt(dto.getAccountingRule().getId()));
            loanProduct.setLinkedToFloatingInterestRate(dto.isIsLinkedToFloatingInterestRates());
            loanProduct.setAccountMovesOutOfNPAOnlyOnArrearsCompletion(dto.isAccountMovesOutOfNPAOnlyOnArrearsCompletion());
            loanProduct.setMinimumDaysBetweenDisbursalAndFirstRepayment(dto.getMinimumDaysBetweenDisbursalAndFirstRepayment());

            loanProduct.setUpdatedAt(Instant.now());
            loanProduct.setCreatedAt(Instant.now());
            loanProduct.setCreatedBy(1L);
            loanProduct.setUpdatedBy(1L);

            loanProductJpaRepository.save(loanProduct);
        }
    }
}
