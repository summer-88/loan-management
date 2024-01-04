package com.lipalater.loan.domain.loan.comp;

import java.security.SecureRandom;

public class RandomPasswordGenerator {

  private static final SecureRandom secureRandom = new SecureRandom();
  private final int numberOfCharactersInPassword;

  public RandomPasswordGenerator(final int numberOfCharactersInPassword) {
    this.numberOfCharactersInPassword = numberOfCharactersInPassword;
  }

  public String generate() {

    final StringBuilder passwordBuilder = new StringBuilder(this.numberOfCharactersInPassword);
    for (int i = 0; i < this.numberOfCharactersInPassword; i++) {
      passwordBuilder.append((char) ((int) (secureRandom.nextDouble() * 26) + 97));
    }
    return passwordBuilder.toString();
  }
}
