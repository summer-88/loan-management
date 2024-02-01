package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.loan.account.model.Loan;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface LoanJpaRepository extends JpaRepository<Loan, Long>,
    JpaSpecificationExecutor<Loan> {

  @Query("""
      select l from Loan l where
      (l.actualDisbursementDate IS NOT NULL and l.actualDisbursementDate > :disbursementDate)
      and l.client.id = :clientId order by l.actualDisbursementDate""")
  List<Loan> getClientOrJLGLoansDisbursedAfter(
      @Param("disbursementDate") LocalDate disbursementDate, @Param("clientId") Long clientId);

  @Query("Select MAX(l.loanCounter) from Loan l where " + "l.client.id = :clientId")
  Integer getMaxClientOrJLGLoanCounter(@Param("clientId") Long clientId);

  @Query("Select MAX(l.loanProductCounter) from Loan l where "
      + "l.client.id = :clientId and l.loanProduct.id = :loanProductId")
  Integer getMaxClientOrJLGLoanProductCounter(Long loanProductId, Long clientId);

  @Query("""
      Select l from Loan l where l.client.id = :clientId""")
  List<Loan> getLoansFromClientId(@Param("clientId") Long clientId);

  @Query("""
      Select l from Loan l where l.id = :id""")
  Loan getLoanFromId(@Param("id") Long id);
}
