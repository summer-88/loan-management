package com.lipalater.loan.app.organisation.cache;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.domain.common.constant.CacheName;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.dto.organization.user.data.UserData;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CacheUser {

  private final UserRepository userRepository;

  @Cacheable(value = CacheName.USER, key = "T(com.lipalater.loan.domain.common.constant.CacheKey).AUTHORIZE + #email", unless = "#result == null")
  public UserData getUserByEmail(String email) {
    if (CharSequenceUtil.isBlank(email)) {
      return null;
    }

    return userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(
        "User with email " + email + " was not found in the database")).toData();
  }

  @CacheEvict(value = CacheName.USER, key = "T(com.lipalater.loan.domain.common.constant.CacheKey).AUTHORIZE + #email")
  public void evictCacheByEmail(String email) {
    // no need to do anything
  }
}
