package com.lipalater.loan.infrastructure.accounting.service;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.dto.accounting.journal.JournalEntryListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastructure.accounting.repository.JournalEntryJpaRepository;
import com.lipalater.loan.infrastructure.util.PageUtils;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Repository
public class JournalEntryRepositoryImpl implements JournalEntryRepository {

  private final JournalEntryJpaRepository journalEntryJpaRepository;

  private final PageUtils pageUtils;

  @Override
  @Transactional
  public JournalEntry save(JournalEntry journalEntry) {
    return journalEntryJpaRepository.saveAndFlush(journalEntry);
  }

  @Override
  @Transactional
  public Optional<JournalEntry> find(Long id) {
    return journalEntryJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }

  @Override
  @Transactional
  public List<JournalEntry> saveAll(List<JournalEntry> journalEntries) {
    return journalEntryJpaRepository.saveAll(journalEntries);
  }

  @Override
  @Transactional
  public PageResponse<JournalEntry> getPage(JournalEntryListQry journalEntryListQry) {
    Page<JournalEntry> page = journalEntryJpaRepository.findAll(
        getConditionSpecification(journalEntryListQry),
        pageUtils.getPageRequest(journalEntryListQry));
    return pageUtils.getPageResponse(page, page.getContent());
  }

  @Override
  @Transactional
  public List<JournalEntry> findByTransactionIdAndReversedAndManualEntry(String transactionId,
      Boolean reversed, Boolean manualEntry) {
    return journalEntryJpaRepository
        .findByTransactionIdAndReversedAndManualEntry(transactionId, reversed, manualEntry);
  }

  @Override
  @Transactional
  public Boolean existsByGlAccountNot(GLAccount glAccount) {
    return journalEntryJpaRepository.existsByGlAccountNot(glAccount);
  }

  @Override
  @Transactional
  public Boolean existsByGlAccount(GLAccount glAccount) {
    return journalEntryJpaRepository.existsByGlAccount(glAccount);
  }

  @Override
  @Transactional
  public List<JournalEntry> findByOfficeAndGlAccountAndReversed(Office office, GLAccount glAccount,
      Boolean reversed) {
    return journalEntryJpaRepository
        .findByOfficeAndGlAccountAndReversed(office,
            glAccount, reversed);
  }

  @Override
  @Transactional
  public JournalEntry findFirstByOfficeAndGlAccountAndCurrencyCodeOrderByIdDesc(Office office,
      GLAccount glAccount, String currencyCode) {
    return journalEntryJpaRepository
        .findFirstByOfficeAndGlAccountAndCurrencyCodeOrderByIdDesc(office, glAccount, currencyCode);
  }

  @Override
  @Transactional
  public JournalEntry findFirstByOfficeAndGlAccountOrderByIdDesc(Office office,
      GLAccount glAccount) {
    return journalEntryJpaRepository.findFirstByOfficeAndGlAccountOrderByIdDesc(office, glAccount);
  }

  @Override
  @Transactional
  public List<JournalEntry> findByOfficeAndTransactionIdAndCurrencyCode(Office office,
      String transactionId, String currencyCode) {
    return journalEntryJpaRepository.findByOfficeAndTransactionIdAndCurrencyCode(office,
        transactionId, currencyCode);
  }

  @Override
  @Transactional
  public List<JournalEntry> findByOfficeAndTransactionId(Office office, String transactionId) {
    return journalEntryJpaRepository.findByOfficeAndTransactionId(office, transactionId);
  }

  private Specification<JournalEntry> getConditionSpecification(
      JournalEntryListQry journalEntryListQry) {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      if (journalEntryListQry.getOfficeId() != null) {
        predicates.add(cb.equal(root.get("office").get("id"), journalEntryListQry.getOfficeId()));
      }

      if (journalEntryListQry.getGlAccountId() != null) {
        predicates.add(
            cb.equal(root.get("glAccount").get("id"), journalEntryListQry.getGlAccountId()));
      }

      if (CharSequenceUtil.isNotBlank(journalEntryListQry.getTransactionId())) {
        predicates.add(cb.equal(root.get("transactionId"), journalEntryListQry.getTransactionId()));
      }

      if (CharSequenceUtil.isNotBlank(journalEntryListQry.getFromDate())) {
        predicates.add(cb.greaterThanOrEqualTo(root.get("transactionDate"),
            LocalDateTimeUtil.parseDate(journalEntryListQry.getFromDate())));
      }

      if (CharSequenceUtil.isNotBlank(journalEntryListQry.getEndDate())) {
        predicates.add(cb.lessThanOrEqualTo(root.get("transactionDate"),
            LocalDateTimeUtil.parseDate(journalEntryListQry.getEndDate())));
      }

      if (CharSequenceUtil.isNotBlank(journalEntryListQry.getTransactionIds())) {
        String[] transactionIdArray = journalEntryListQry.getTransactionIds().split(",");
        predicates.add(root.get("loanTransaction").get("id").in((Object[]) transactionIdArray));
      }

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }
}
