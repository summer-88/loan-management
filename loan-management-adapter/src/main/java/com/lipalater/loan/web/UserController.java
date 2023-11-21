package com.lipalater.loan.web;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.api.UserService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.data.StringResult;
import com.lipalater.loan.dto.organization.user.UserDTO;
import com.lipalater.loan.dto.organization.user.UserDetailDTO;
import com.lipalater.loan.dto.organization.user.UserListQry;
import com.lipalater.loan.dto.organization.user.UserSaveCmd;
import com.lipalater.loan.dto.shared.IdCmd;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(value = "/user")
@RequiredArgsConstructor
@RestController
@ApiVersion("1")
public class UserController {

    private final UserService userService;

    @Value("${user.default-password}")
    private String defaultPassword;

    @PostMapping(value = "/save")
    @Operation(summary = "saveUser")
    public SingleResponse<Result> saveUser(@RequestBody @Validated UserSaveCmd userSaveCmd){
        if (userSaveCmd.getId() == null && CharSequenceUtil.isNotBlank(userSaveCmd.getPassword())) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            userSaveCmd.setPassword(encoder.encode(userSaveCmd.getPassword()));
        }

        return userService.saveUser(userSaveCmd);
    }

    @GetMapping(value = "/detail")
    @Operation(summary = "getUserDetail")
    public SingleResponse<UserDetailDTO> detail(@RequestParam Integer id) {
        return userService.findUserById(id);
    }

    @DeleteMapping(value = "/deleteByIds")
    @Operation(summary = "deleteUsers")
    public SingleResponse<StringResult> deleteByIds(@RequestParam String ids) {
        return userService.deleteByIds(ids);
    }

    @PostMapping(value = "/reset")
    @Operation(summary = "resetPassword")
    public SingleResponse<Result> reset(@RequestBody @Validated IdCmd idCmd) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return userService.reset(idCmd.getId(), encoder.encode(defaultPassword));
    }

    @GetMapping(value = "/page")
    @Operation(summary = "getUserPage")
    public PageResponse<UserDTO> page(UserListQry userListQry) {
        return userService.page(userListQry);
    }
}
