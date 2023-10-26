package com.lipalater.loan.web;

import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.vo.LoginVo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(value = "/user")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class UserController {

    public ResponseEntity<LoginVo> signup(){

        return ResponseEntity.ok(new LoginVo(""));
    }

}
