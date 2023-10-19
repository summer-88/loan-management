package com.lipalater.loan.security.service;

import com.lipalater.loan.security.SecurityUtils;
import com.lipalater.loan.security.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class UserService {

   private final com.lipalater.loan.security.repository.UserRepository userRepository;

   public UserService(com.lipalater.loan.security.repository.UserRepository userRepository) {
      this.userRepository = userRepository;
   }

   @Transactional(readOnly = true)
   public Optional<User> getUserWithAuthorities() {
      return SecurityUtils.getCurrentUsername().flatMap(userRepository::findOneWithAuthoritiesByUsername);
   }

}
