package com.lipalater.loan.security.rest.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * DTO for storing a user's credentials.
 */
@Getter
@Setter
public class LoginDto {

   @NotBlank
   @Size(min = 1, max = 50)
   private String username;

   @NotBlank
   @Size(min = 4, max = 100)
   private String password;

   private boolean rememberMe;

}
