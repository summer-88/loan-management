package com.lipalater.loan.vo;

import com.lipalater.loan.dto.organization.user.UserDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "bpmn xml 请求参数")
public class LoginVo implements Serializable {

  @Serial
  private static final long serialVersionUID = 7812250865153811956L;

  private UserDTO user;

  private String token;

  private String permissionCodes;
}
