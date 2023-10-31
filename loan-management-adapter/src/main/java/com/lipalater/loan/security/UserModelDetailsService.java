package com.lipalater.loan.security;

import com.lipalater.loan.domain.organisation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.validator.internal.constraintvalidators.hv.EmailValidator;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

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
   public UserDetails loadUserByUsername(final String login) {
      log.debug("Authenticating user '{}'", login);
      if (new EmailValidator().isValid(login, null)) {
         return userRepository.findByEmail(login)
                 .map(user -> createSpringSecurityUser(login, user))
                 .orElseThrow(() -> new UsernameNotFoundException("User with email " + login + " was not found in the database"));
      }
      return userRepository.findByUserName(login)
              .map(user -> createSpringSecurityUser(login, user))
              .orElseThrow(() -> new UsernameNotFoundException("User " + login + " was not found in the database"));

   }

   private User createSpringSecurityUser(String lowercaseLogin, com.lipalater.loan.domain.organisation.model.User user) {
      if (!user.isActivated()) {
         throw new UserNotActivatedException("User " + lowercaseLogin + " was not activated");
      }
      List<GrantedAuthority> grantedAuthorities = new ArrayList<>(1);
      SimpleGrantedAuthority simpleGrantedAuthority = new SimpleGrantedAuthority("all");
      grantedAuthorities.add(simpleGrantedAuthority);
      return new User(user.getUserName(),
              user.getPassword(),
         grantedAuthorities);
   }
}
