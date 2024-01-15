package com.lipalater.loan.domain.loan.account.model;


import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.loan.rescheduleloan.model.LoanRescheduleRequest;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_loan_reschedule_request_term_variations_mapping")
public class LoanRescheduleRequestToTermVariationMapping extends
    BaseEntity<LoanRescheduleRequestToTermVariationMapping> {

  @Serial
  private static final long serialVersionUID = 5114603052622539919L;

  @ManyToOne(optional = false, cascade = CascadeType.ALL)
  @JoinColumn(name = "loan_reschedule_request_id", nullable = false)
  private LoanRescheduleRequest loanRescheduleRequest;

  @ManyToOne(optional = false, cascade = CascadeType.PERSIST)
  @JoinColumn(name = "loan_term_variations_id", nullable = false)
  private LoanTermVariations loanTermVariations;

  protected LoanRescheduleRequestToTermVariationMapping() {

  }

  private LoanRescheduleRequestToTermVariationMapping(
      final LoanRescheduleRequest loanRescheduleRequest,
      final LoanTermVariations loanTermVariations) {
    this.loanRescheduleRequest = loanRescheduleRequest;
    this.loanTermVariations = loanTermVariations;
  }

  public static LoanRescheduleRequestToTermVariationMapping createNew(
      final LoanRescheduleRequest loanRescheduleRequest,
      final LoanTermVariations loanTermVariation) {
    return new LoanRescheduleRequestToTermVariationMapping(loanRescheduleRequest,
        loanTermVariation);
  }

}
