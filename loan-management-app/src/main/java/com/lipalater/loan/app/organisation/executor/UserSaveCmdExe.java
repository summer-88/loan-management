package com.lipalater.loan.app.organisation.executor;

import cn.hutool.core.text.CharSequenceUtil;
import com.lipalater.loan.app.DataValidator;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.model.UserRole;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.domain.organisation.repository.UserRoleRepository;
import com.lipalater.loan.domain.shared.IdToModelHandler;
import com.lipalater.loan.dto.organization.user.UserSaveCmd;
import com.lipalater.loan.infrastracture.organisation.mapper.UserMapper;
import io.vavr.control.Either;
import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@RequiredArgsConstructor
@Component
public class UserSaveCmdExe {
    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final OfficeRepository officeRepository;
    private final UserMapper userMapper;

    @Transactional(rollbackFor = Exception.class)
    public User execute(UserSaveCmd userSaveCmd) {
        DataValidator dataValidator;

        if (userSaveCmd.getId() == null) {
            dataValidator = DataValidator
                    .forData(userSaveCmd)
                    .addValidator(user -> CharSequenceUtil.isNotBlank(user.getPassword()) ? Either.left(Boolean.TRUE) : Either.right("Password is required"))
                    .addValidator(user -> userRepository.findByEmail(user.getEmail()).isEmpty() ? Either.left(Boolean.TRUE) : Either.right("Email already exists"))
                    .addValidator(user -> userRepository.findByUserName(user.getUserName()).isEmpty() ? Either.left(Boolean.TRUE) : Either.right("User name already exists"))
                    .addValidator(user -> officeRepository.find(user.getOfficeId()).isPresent() ? Either.left(Boolean.TRUE) : Either.right("Office does not exist"))
                    ;
        } else {
            dataValidator =  DataValidator
                    .forData(userSaveCmd)
                    .addValidator(u -> {
                        User user = userRepository.find(u.getId()).orElse(null);

                        if (user == null) {
                            return Either.right("User does not exist");
                        }

                        if (!u.getUserName().equalsIgnoreCase(user.getUserName())) {
                            User userExist = userRepository.findByUserName(u.getUserName()).orElse(null);
                            if (userExist != null) {
                                return Either.right("User name already exists");
                            }
                        }

                        if (!u.getEmail().equalsIgnoreCase(user.getEmail())) {
                            User userExist = userRepository.findByEmail(u.getEmail()).orElse(null);
                            if (userExist != null) {
                                return Either.right("User email already exists");
                            }
                        }

                        return Either.left(Boolean.TRUE);
                    })
                    ;
        }

        Assert.isTrue(dataValidator.validateData(), dataValidator.getErrorMessage());

        User user = userRepository.save(userMapper.cmdToDomain(userSaveCmd));

        userRoleRepository.deleteByUserId(user.getId());

        userRoleRepository.saveRoles(Arrays.asList(userSaveCmd.getRoleIds().split(","))
                .stream().map(r -> UserRole.builder().user(IdToModelHandler.handle(User.class, user.getId())).role(IdToModelHandler.handle(
                    Role.class, Integer.parseInt(r))).build()).toList());

        return user;
    }

    public User resetExecute(Integer id, String newPassword) {
        User user = userRepository.find(id).orElse(null);
        Assert.isTrue(user != null, "User does not exist");

        user.setPassword(newPassword);
        return userRepository.save(user);
    }
}
