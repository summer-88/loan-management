package com.lipalater.loan.domain.util;

import com.lipalater.loan.domain.common.constant.CacheName;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserIdNameHandler {

  private final UserRepository userRepository;

  @Cacheable(value = CacheName.USER, key = "T(com.lipalater.loan.domain.common.constant.CacheKey).ID + #userId", unless = "#result == null")
  public String getUserName(Long userId) {
    if (userId == null) {
      return null;
    }

    log.info("Fetching user name for user id {} from DB", userId);
    return userRepository.find(userId).map(User::getUserName).orElse(null);
  }
}
