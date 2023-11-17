package com.lipalater.loan.web;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.api.UserService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.UserDTO;
import com.lipalater.loan.dto.organization.user.UserSaveCmd;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(value = "/user")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class UserController {

    private final UserService userService;

    @PostMapping(value = "/save")
    @Operation(summary = "saveUser")
    public SingleResponse<UserDTO> saveUser(@RequestBody UserSaveCmd userSaveCmd){
        if (userSaveCmd.getId() == null && CharSequenceUtil.isNotBlank(userSaveCmd.getPassword())) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            userSaveCmd.setPassword(encoder.encode(userSaveCmd.getPassword()));
        }

        return userService.saveUser(userSaveCmd);
    }
}
