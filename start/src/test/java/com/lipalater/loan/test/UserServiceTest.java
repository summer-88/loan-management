package com.lipalater.loan.test;

import com.lipalater.loan.domain.util.UserIdNameHandler;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@Slf4j
@SpringBootTest
class UserServiceTest {

  @Resource
  private UserIdNameHandler userIdNameHandler;

  @Test
  void cacheTest() {
    String userName = userIdNameHandler.getUserName(1l);
    log.info("first call userName: {}", userName);
    userName = userIdNameHandler.getUserName(1l);
    log.info("second call userName: {}", userName);
  }
}
