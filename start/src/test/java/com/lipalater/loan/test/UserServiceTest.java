package com.lipalater.loan.test;

import com.lipalater.loan.domain.util.UserIdNameHandler;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceTest {

  @Resource
  private UserIdNameHandler userIdNameHandler;

  @Test
  void cacheTest() {
    String userName = userIdNameHandler.getUserName(1l);
    System.out.println(userName);
    userName = userIdNameHandler.getUserName(1l);
    System.out.println(userName);
  }
}
