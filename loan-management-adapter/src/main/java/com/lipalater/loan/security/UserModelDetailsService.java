package com.lipalater.loan.security;

import com.lipalater.loan.api.UserService;
import com.lipalater.loan.dto.data.UserDTO;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
import java.util.Optional;

/**
 * Authenticate a user from the database.
 */
@Slf4j
@RequiredArgsConstructor
@Component("userDetailsService")
public class UserModelDetailsService implements UserDetailsService {

   private final UserService userService;

   @Override
   @Transactional
   public UserDetails loadUserByUsername(final String login) {
      log.debug("Authenticating user '{}'", login);
      SingleResponse<UserDTO> userDTOSingleResponse = userService.findUserByEmail(login);
      if(userDTOSingleResponse.getData() == null){
         userDTOSingleResponse = userService.findUserByUserName(login);
      }
      Optional<UserDTO> userDTO = Optional.of(userDTOSingleResponse.getData());
      return userDTO.map(user -> createSpringSecurityUser(login, user))
              .orElseThrow(() -> new UsernameNotFoundException("User with email " + login + " was not found in the database"));

   }

   private User createSpringSecurityUser(String lowercaseLogin, UserDTO userDTO) {
      if (!userDTO.isActivated()) {
         throw new UserNotActivatedException("User " + lowercaseLogin + " was not activated");
      }
      List<GrantedAuthority> grantedAuthorities = new ArrayList<>(1);
      SimpleGrantedAuthority simpleGrantedAuthority = new SimpleGrantedAuthority("all");
      grantedAuthorities.add(simpleGrantedAuthority);
      return new User(userDTO.getUserName(),
              userDTO.getPassword(),
         grantedAuthorities);
   }
}
