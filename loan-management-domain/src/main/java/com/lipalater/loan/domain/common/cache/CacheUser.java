package com.lipalater.loan.domain.common.cache;

import com.lipalater.loan.domain.common.constant.CacheName;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CacheUser {

  private final UserRepository userRepository;

  @Cacheable(value = CacheName.USER, key = "T(com.lipalater.loan.domain.common.constant.CacheKey).AUTHORIZE + #email", sync = true)
  public User getUserByEmail(String email) {
    return userRepository.findByEmail(email).orElseThrow(() -> new BizException(
        "User with email " + email + " was not found in the database"));
  }

  @CacheEvict(value = CacheName.USER, key = "T(com.lipalater.loan.domain.common.constant.CacheKey).AUTHORIZE + #email")
  public void evictCacheByEmail(String email) {
    // no need to do anything
  }
}
