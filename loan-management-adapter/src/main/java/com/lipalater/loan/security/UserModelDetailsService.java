package com.lipalater.loan.security;

import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.validator.internal.constraintvalidators.hv.EmailValidator;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Authenticate a user from the database.
 */
@Slf4j
@RequiredArgsConstructor
@Component("userDetailsService")
public class UserModelDetailsService implements UserDetailsService {

   private final UserRepository userRepository;

   @Override
   @Transactional
   public UserDetails loadUserByUsername(final String login) throws UsernameNotFoundException {
      log.debug("Authenticating user '{}'", login);
      User user;
      if (new EmailValidator().isValid(login, null)) {
         user = userRepository.findByEmail(login)
                 .orElseThrow(() -> new UsernameNotFoundException("User with email " + login + " was not found in the database"));
      }else {
          user = userRepository.findByUserName(login)
                  .orElseThrow(() -> new UsernameNotFoundException("User " + login + " was not found in the database"));
      }
      return new CustomUser(user);
   }
}
