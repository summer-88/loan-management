package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.app.DataValidator;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.dto.UserAddCmd;
import io.vavr.control.Either;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class UserAddCmdExe {
    private final UserRepository userRepository;
    private final OfficeRepository officeRepository;

    public User execute(UserAddCmd userAddCmd) {
        log.info("Executing user add command");
        boolean b = DataValidator
                .forData(userAddCmd)
                .addValidator(user -> userRepository.findByEmail(user.getEmail()).isEmpty() ? Either.left(Boolean.TRUE) : Either.right("Email already exists"))
                .addValidator(user -> userRepository.findByUserName(user.getUserName()).isEmpty() ? Either.left(Boolean.TRUE) : Either.right("User name already exists"))
                .addValidator(user -> officeRepository.find(user.getOfficeId()).isPresent() ? Either.left(Boolean.TRUE) : Either.right("Office does not exist"))
                .validateData();
        if (b) {

        }

        return new User();
    }
}
