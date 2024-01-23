package com.lipalater.loan.domain.tax.entity;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.tax.data.TaxComponentData;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_tax_component")
public class TaxComponent extends AuditableEntity<TaxComponent> {

  @Serial
  private static final long serialVersionUID = -3723692683190998996L;

  @Column(name = "name", length = 100)
  private String name;

  @Column(name = "percentage", scale = 6, precision = 19, nullable = false)
  private BigDecimal percentage;

  @Column(name = "debit_account_type_enum")
  private GLAccountType debitAccountType;

  @ManyToOne
  @JoinColumn(name = "debit_account_id")
  private GLAccount debitAccount;

  @Column(name = "credit_account_type_enum")
  private GLAccountType creditAccountType;

  @ManyToOne
  @JoinColumn(name = "credit_account_id")
  private GLAccount creditAccount;

  @Column(name = "start_date", nullable = false)
  private LocalDate startDate;

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
  @JoinColumn(name = "tax_component_id", referencedColumnName = "id", nullable = false)
  private Set<TaxComponentHistory> taxComponentHistories = new HashSet<>();

  @OneToMany(cascade = CascadeType.DETACH, mappedBy = "taxComponent", orphanRemoval = false, fetch = FetchType.EAGER)
  private Set<TaxGroupMappings> taxGroupMappings = new HashSet<>();

  protected TaxComponent() {

  }

  private TaxComponent(final String name, final BigDecimal percentage,
      final GLAccountType debitAccountType, final GLAccount debitAccount,
      final GLAccountType creditAccountType, final GLAccount creditAccount,
      final LocalDate startDate) {
    this.name = name;
    this.percentage = percentage;
    if (debitAccountType != null) {
      this.debitAccountType = debitAccountType;
    }
    this.debitAccount = debitAccount;
    if (creditAccountType != null) {
      this.creditAccountType = creditAccountType;
    }
    this.creditAccount = creditAccount;
    this.startDate = startDate;
  }

  public static TaxComponent createTaxComponent(final String name, final BigDecimal percentage,
      final GLAccountType debitAccountType,
      final GLAccount debitAccount, final GLAccountType creditAccountType,
      final GLAccount creditAccount, final LocalDate startDate) {
    return new TaxComponent(name, percentage, debitAccountType, debitAccount, creditAccountType,
        creditAccount, startDate);
  }


  public LocalDate startDate() {
    return this.startDate;
  }

  public BigDecimal getApplicablePercentage(final LocalDate date) {
    BigDecimal percentage = null;
    if (occursOnDayFrom(date)) {
      percentage = getPercentage();
    } else {
      for (TaxComponentHistory componentHistory : taxComponentHistories) {
        if (componentHistory.occursOnDayFromAndUpToAndIncluding(date)) {
          percentage = componentHistory.getPercentage();
          break;
        }
      }
    }
    return percentage;
  }

  private boolean occursOnDayFrom(final LocalDate target) {
    return target != null && target.isAfter(startDate());
  }


  public Collection<LocalDate> allStartDates() {
    List<LocalDate> dates = new ArrayList<>();
    dates.add(startDate());
    for (TaxComponentHistory componentHistory : taxComponentHistories) {
      dates.add(componentHistory.startDate());
    }

    return dates;
  }

  public TaxComponentData toData() {
    return new TaxComponentData(
        getId(),
        getName(),
        getPercentage(),
        getDebitAccountType(),
        getDebitAccount() != null ? getDebitAccount().toData() : null,
        getCreditAccountType(),
        getCreditAccount() != null ? getCreditAccount().toData() : null,
        getStartDate(),
        getTaxComponentHistories().stream().map(TaxComponentHistory::toData).toList()
    );
  }

}
