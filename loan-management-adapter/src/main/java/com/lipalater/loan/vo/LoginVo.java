package com.lipalater.loan.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;

@Getter
@AllArgsConstructor
public class LoginVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 7812250865153811956L;

    private String token;

}
