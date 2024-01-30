package com.lipalater.loan.app.product.loan;

import com.lipalater.loan.api.loan.LoanProductService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.product.loan.command.CreateLoanProductCommand;
import com.lipalater.loan.app.product.loan.command.UpdateLoanProductCommand;
import com.lipalater.loan.domain.loan.product.repository.LoanProductRepository;
import com.lipalater.loan.domain.loan.product.service.LoanProductReaServiceImpl;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.product.loan.GetLoanProductPageResponse;
import com.lipalater.loan.dto.product.loan.PostLoanProductsRequest;
import com.lipalater.loan.dto.product.loan.PutLoanProductsRequest;
import com.lipalater.loan.dto.product.loan.data.LoanProductData;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.loan.mapper.LoanProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class LoanProductServiceImpl implements LoanProductService {

  private final SynchronousCommandProcessingService<CreateLoanProductCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateLoanProductCommand, Result> update;

  private final LoanProductRepository loanProductRepository;

  private final LoanProductMapper loanProductMapper;

  private final LoanProductReaServiceImpl loanProductReaServiceImpl;

  @Transactional
  @Override
  public SingleResponse<Result> createLoanProduct(PostLoanProductsRequest postLoanProductsRequest) {
    return create.processAndLogCommand(new CreateLoanProductCommand(postLoanProductsRequest));
  }

  @Transactional
  @Override
  public SingleResponse<Result> updateLoanProduct(Long loanProductId,
      PutLoanProductsRequest putLoanProductsRequest) {
    return update.processAndLogCommand(
        new UpdateLoanProductCommand(loanProductId, putLoanProductsRequest));
  }

  @Transactional
  @Override
  public SingleResponse<LoanProductData> retrieveLoanProduct(Long loanProductId) {
    return SingleResponse.of(loanProductReaServiceImpl.retrieveLoanProduct(loanProductId));
  }

  @Transactional
  @Override
  public PageResponse<GetLoanProductPageResponse> retrieveAllLoanProducts(int pageSize,
      int pageIndex) {
    Page<GetLoanProductPageResponse> map = loanProductRepository.findAll(
            Pageable.ofSize(pageSize).withPage(pageIndex))
        .map(loanProductMapper::toGetLoanProductPageResponse);
    return PageResponse.of(map.getContent(), (int) map.getTotalElements(), map.getSize(),
        map.getNumber());
  }

}
