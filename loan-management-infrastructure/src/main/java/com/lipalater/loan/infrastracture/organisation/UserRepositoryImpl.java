package com.lipalater.loan.infrastracture.organisation;

import com.lipalater.loan.domain.organisation.enums.UserStatus;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.domain.shared.BaseEnum;
import com.lipalater.loan.dto.organization.user.UserListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.infrastracture.organisation.entity.UserEntity;
import com.lipalater.loan.infrastracture.organisation.mapper.UserMapper;
import com.lipalater.loan.infrastracture.organisation.repository.UserJpaRepository;
import com.lipalater.loan.infrastracture.util.PageUtils;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class UserRepositoryImpl implements UserRepository {

    private final UserJpaRepository userJpaRepository;

    private final UserMapper userMapper;

    private final PageUtils pageUtils;

    @Override
    public User save(User user) {
        UserEntity entity = userMapper.toEntity(user);
        entity = userJpaRepository.save(entity);
        return userMapper.toDomain(entity);
    }

    @Override
    @Transactional
    public Optional<User> find(Integer id) {
        return userJpaRepository.findById(id).map(userMapper::toDomain);
    }

    @Override
    public Integer delete(Integer id) {
        userJpaRepository.deleteById(id);

        return id;
    }

    @Override
    @Transactional
    public Optional<User> findByEmail(String email) {
        return userJpaRepository.findByEmailIgnoreCase(email).map(userMapper::toDomain);
    }

    @Override
    @Transactional
    public Optional<User> findByUserName(String userName) {
        return userJpaRepository.findByUserNameIgnoreCase(userName).map(userMapper::toDomain);
    }

    @Override
    @Transactional
    public void deleteByIds(String ids) {
         userJpaRepository.deleteAllById(Arrays.asList(ids.split(",")).stream().map(Integer::parseInt).toList());
    }

    @Override
    public PageResponse<User> findAll(UserListQry userListQry) {
        Page<UserEntity> page = userJpaRepository.findAll(getConditionSpecification(userListQry), pageUtils.getPageRequest(userListQry));
        return pageUtils.getPageResponse(page, userMapper.toDomainList(page.getContent()));
    }

    private Specification<UserEntity> getConditionSpecification(UserListQry userListQry) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (userListQry.getOfficeId() != null) {
                predicates.add(cb.equal(root.get("officeId"), userListQry.getOfficeId()));
            }

            if (StringUtils.hasText(userListQry.getFullName())) {
                if (userListQry.getFullName().split(" ").length == 1) {
                    predicates.add(cb.or(cb.like(root.get("firstName"), "%" + userListQry.getFullName() + "%"),
                            cb.like(root.get("lastName"), "%" + userListQry.getFullName() + "%")));
                } else {
                    predicates.add(cb.and(cb.like(root.get("firstName"), "%" + userListQry.getFullName().split(" ")[0] + "%"),
                            cb.like(root.get("lastName"), "%" + userListQry.getFullName().split(" ")[1] + "%")));
                }
            }

            if (StringUtils.hasText(userListQry.getPhoneNumber())) {
                if (userListQry.getPhoneNumber().split(" ").length == 1) {
                    predicates.add(cb.equal(root.get("phoneNumber"), userListQry.getPhoneNumber()));
                } else {
                    predicates.add(cb.and(cb.equal(root.get("callingCode"), userListQry.getPhoneNumber().split(" ")[0]),
                            cb.equal(root.get("phoneNumber"), userListQry.getPhoneNumber().split(" ")[1])));
                }
            }

            if (StringUtils.hasText(userListQry.getStatus())) {
                predicates.add(cb.equal(root.get("status"), BaseEnum.getEnumFromString(UserStatus.class, userListQry.getStatus())));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
