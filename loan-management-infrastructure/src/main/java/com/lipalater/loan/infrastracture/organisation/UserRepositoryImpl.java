package com.lipalater.loan.infrastracture.organisation;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.infrastracture.organisation.entity.UserEntity;
import com.lipalater.loan.infrastracture.organisation.mapper.UserMapper;
import com.lipalater.loan.infrastracture.organisation.repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class UserRepositoryImpl implements UserRepository {

    private final UserJpaRepository userJpaRepository;

    private final UserMapper userMapper;

    @Override
    public User save(User user) {
        UserEntity entity = userMapper.toEntity(user);
        entity = userJpaRepository.save(entity);
        return userMapper.toDomain(entity);
    }

    @Override
    public User find(Integer id) {
        return userJpaRepository.findById(id).map(userMapper::toDomain)
                .orElseThrow(() -> ExceptionFactory.notFound("User", id));
    }

    @Override
    public Integer delete(Integer id) {
        userJpaRepository.deleteById(id);

        return id;
    }

    @Transactional
    @Override
    public User findByEmail(String email) {
        Optional<UserEntity> byEmail = userJpaRepository.findByEmail(email);
        Optional<User> user = byEmail.map(userMapper::toDomain);
        return user.orElse(null);
    }
}
