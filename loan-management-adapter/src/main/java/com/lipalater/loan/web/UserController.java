package com.lipalater.loan.web;

import com.lipalater.loan.api.UserService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.UserAddCmd;
import com.lipalater.loan.dto.data.UserDTO;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(value = "/user")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class UserController {

    private final UserService userService;

    @PostMapping
    public SingleResponse<UserDTO> signup(UserAddCmd userAddCmd){
        return userService.singUp(userAddCmd);
    }

}
