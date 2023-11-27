package com.lipalater.loan.domain.common.cache;

import com.lipalater.loan.domain.common.constant.CacheName;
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
  public User getUser(String email) {
    return userRepository.findByEmail(email).orElse(null);
  }

  @CacheEvict(value = CacheName.USER, key = "T(com.lipalater.loan.domain.common.constant.CacheKey).AUTHORIZE + #email")
  public void evictCache(String email) {
    // no need to do anything
  }
}
