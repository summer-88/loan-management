package com.lipalater.loan.infrastructure.accounting.service;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.dto.accounting.journal.JournalEntryListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastructure.accounting.entity.JournalEntryEntity;
import com.lipalater.loan.infrastructure.accounting.mapper.GLAccountMapper;
import com.lipalater.loan.infrastructure.accounting.mapper.JournalEntryMapper;
import com.lipalater.loan.infrastructure.accounting.repository.JournalEntryJpaRepository;
import com.lipalater.loan.infrastructure.organisation.mapper.OfficeMapper;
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

  private final JournalEntryMapper journalEntryMapper;

  private final GLAccountMapper glAccountMapper;

  private final JournalEntryJpaRepository journalEntryJpaRepository;

  private final PageUtils pageUtils;

  private final OfficeMapper officeMapper;

  @Override
  @Transactional
  public JournalEntry save(JournalEntry journalEntry) {
    JournalEntryEntity entity = journalEntryMapper.toEntity(journalEntry);
    entity = journalEntryJpaRepository.save(entity);
    return journalEntryMapper.toDomain(entity);
  }

  @Override
  @Transactional
  public Optional<JournalEntry> find(Long id) {
    return journalEntryJpaRepository.findById(id).map(journalEntryMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }

  @Override
  @Transactional
  public List<JournalEntry> saveAll(List<JournalEntry> journalEntries) {
    return journalEntryMapper.toDomainList(
        journalEntryJpaRepository.saveAll(journalEntryMapper.toEntityList(journalEntries)));
  }

  @Override
  @Transactional
  public PageResponse<JournalEntry> getPage(JournalEntryListQry journalEntryListQry) {
    Page<JournalEntryEntity> page = journalEntryJpaRepository.findAll(
        getConditionSpecification(journalEntryListQry),
        pageUtils.getPageRequest(journalEntryListQry));
    return pageUtils.getPageResponse(page, journalEntryMapper.toDomainList(page.getContent()));
  }

  @Override
  @Transactional
  public List<JournalEntry> findByTransactionIdAndReversedAndManualEntry(String transactionId,
      Boolean reversed, Boolean manualEntry) {
    return journalEntryMapper.toDomainList(journalEntryJpaRepository
        .findByTransactionIdAndReversedAndManualEntry(transactionId, reversed, manualEntry));
  }

  @Override
  @Transactional
  public Boolean existsByGlAccountNot(GLAccount glAccount) {
    return journalEntryJpaRepository.existsByGlAccountNot(glAccountMapper.toEntity(glAccount));
  }

  @Override
  @Transactional
  public Boolean existsByGlAccount(GLAccount glAccount) {
    return journalEntryJpaRepository.existsByGlAccount(glAccountMapper.toEntity(glAccount));
  }

  @Override
  @Transactional
  public List<JournalEntry> findByOfficeAndGlAccountAndReversed(Office office, GLAccount glAccount,
      Boolean reversed) {
    return journalEntryJpaRepository
        .findByOfficeAndGlAccountAndReversed(officeMapper.toEntity(office),
            glAccountMapper.toEntity(glAccount), reversed).stream()
        .map(journalEntryMapper::toDomain).toList();
  }

  @Override
  @Transactional
  public JournalEntry findFirstByOfficeAndGlAccountAndCurrencyCodeOrderByIdDesc(Office office,
      GLAccount glAccount, String currencyCode) {
    return journalEntryMapper.toDomain(journalEntryJpaRepository
        .findFirstByOfficeAndGlAccountAndCurrencyCodeOrderByIdDesc(officeMapper.toEntity(office),
            glAccountMapper.toEntity(glAccount), currencyCode));
  }

  @Override
  @Transactional
  public JournalEntry findFirstByOfficeAndGlAccountOrderByIdDesc(Office office,
      GLAccount glAccount) {
    return journalEntryMapper.toDomain(journalEntryJpaRepository
        .findFirstByOfficeAndGlAccountOrderByIdDesc(officeMapper.toEntity(office),
            glAccountMapper.toEntity(glAccount)));
  }

  @Override
  @Transactional
  public List<JournalEntry> findByOfficeAndTransactionIdAndCurrencyCode(Office office,
      String transactionId, String currencyCode) {
    return journalEntryMapper.toDomainList(
        journalEntryJpaRepository.findByOfficeAndTransactionIdAndCurrencyCode(
            officeMapper.toEntity(office), transactionId, currencyCode));
  }

  @Override
  @Transactional
  public List<JournalEntry> findByOfficeAndTransactionId(Office office, String transactionId) {
    return journalEntryMapper.toDomainList(
        journalEntryJpaRepository.findByOfficeAndTransactionId(officeMapper.toEntity(office),
            transactionId));
  }

  private Specification<JournalEntryEntity> getConditionSpecification(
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

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }
}
