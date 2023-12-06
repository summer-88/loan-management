package com.lipalater.loan.infrastracture.organisation;

import com.lipalater.loan.domain.common.enums.CommonStatus;
import com.lipalater.loan.domain.organisation.model.Staff;
import com.lipalater.loan.domain.organisation.repository.StaffRepository;
import com.lipalater.loan.domain.shared.BaseEnum;
import com.lipalater.loan.dto.organization.staff.StaffListQry;
import com.lipalater.loan.dto.organization.staff.StaffOfficeListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastracture.organisation.entity.StaffEntity;
import com.lipalater.loan.infrastracture.organisation.mapper.StaffMapper;
import com.lipalater.loan.infrastracture.organisation.repository.StaffJpaRepository;
import com.lipalater.loan.infrastracture.util.PageUtils;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

@RequiredArgsConstructor
@Repository
public class StaffRepositoryImpl implements StaffRepository {

  private final StaffJpaRepository staffJpaRepository;

  private final StaffMapper staffMapper;

  private final PageUtils pageUtils;

  @Override
  public Staff save(Staff staff) {
    StaffEntity entity = staffMapper.toEntity(staff);
    entity = staffJpaRepository.save(entity);
    return staffMapper.toDomain(entity);
  }

  @Override
  public Optional<Staff> find(Long id) {
    return staffJpaRepository.findById(id).map(staffMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    staffJpaRepository.deleteById(id);

    return id;
  }

  @Override
  public Staff findByOfficeIdAndFirstNameIgnoreCaseAndLastNameIgnoreCase(Long officeId,
      String firstName, String lastName) {
    return staffJpaRepository.findByOfficeIdAndFirstNameIgnoreCaseAndLastNameIgnoreCase(officeId,
        firstName, lastName).map(staffMapper::toDomain).orElse(null);
  }

  @Override
  public PageResponse<Staff> findAll(StaffListQry staffListQry) {
    Page<StaffEntity> page = staffJpaRepository.findAll(getConditionSpecification(staffListQry),
        pageUtils.getPageRequest(staffListQry));
    return pageUtils.getPageResponse(page, staffMapper.toDomainList(page.getContent()));
  }

  @Override
  public List<Staff> findByOffice(StaffOfficeListQry staffOfficeListQry) {
    if (staffOfficeListQry.getIsLoanOfficer() != null) {
      return staffMapper.toDomainList(
          staffJpaRepository.findByOfficeIdAndIsLoanOfficer(staffOfficeListQry.getOfficeId(),
              staffOfficeListQry.getIsLoanOfficer()));
    }
    return staffMapper.toDomainList(
        staffJpaRepository.findByOfficeId(staffOfficeListQry.getOfficeId()));
  }

  private Specification<StaffEntity> getConditionSpecification(StaffListQry staffListQry) {
    return (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      if (staffListQry.getOfficeId() != null) {
        predicates.add(cb.equal(root.get("officeId"), staffListQry.getOfficeId()));
      }

      if (StringUtils.hasText(staffListQry.getDisplayName())) {
        if (staffListQry.getDisplayName().split(" ").length == 1) {
          predicates.add(
              cb.or(cb.like(root.get("firstName"), "%" + staffListQry.getDisplayName() + "%"),
                  cb.like(root.get("lastName"), "%" + staffListQry.getDisplayName() + "%")));
        } else {
          predicates.add(cb.and(
              cb.like(root.get("firstName"),
                  "%" + staffListQry.getDisplayName().split(" ")[0] + "%"),
              cb.like(root.get("lastName"),
                  "%" + staffListQry.getDisplayName().split(" ")[1] + "%")));
        }
      }

      if (StringUtils.hasText(staffListQry.getStatus())) {
        predicates.add(cb.equal(root.get("status"),
            BaseEnum.getEnumFromString(CommonStatus.class, staffListQry.getStatus())));
      }

      if (staffListQry.getIsLoanOfficer() != null) {
        predicates.add(cb.equal(root.get("isLoanOfficer"), staffListQry.getIsLoanOfficer()));
      }

      return cb.and(predicates.toArray(new Predicate[0]));
    };
  }
}
