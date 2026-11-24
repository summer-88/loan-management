package com.lipalater.loan.test;

import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import javax.crypto.KeyGenerator;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * This is for integration test.
 * <p>
 * Created by fulan.zjf on 2017/11/29.
 */
@Slf4j
@SpringBootTest
class CustomerServiceTest {

  @Test
  void SecretKey() throws NoSuchAlgorithmException {
    KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA512");
    keyGen.init(512);
    byte[] secretKey = keyGen.generateKey().getEncoded();
    String base64SecretKey = Base64.getEncoder().encodeToString(secretKey);
    log.info("jwt.base64-secret={}", base64SecretKey);
    // @formatter:on
  }

  @Test
  void test() {
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    String encode = encoder.encode("P@ssw0rd");
    log.info("encoded password: {}", encode);
  }

}
