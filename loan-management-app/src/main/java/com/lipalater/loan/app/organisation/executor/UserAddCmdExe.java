package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.app.DataValidator;
import com.lipalater.loan.app.organisation.executor.validator.EmailUniqeValidator;
import com.lipalater.loan.app.organisation.executor.validator.UserNameUniqeValidator;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.UserAddCmd;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class UserAddCmdExe {
    private final UserNameUniqeValidator userNameUniqeValidator;
    private final EmailUniqeValidator emailUniqeValidator;
    public User execute(UserAddCmd userAddCmd) {
        log.info("Executing user add command");
        DataValidator<UserAddCmd> userAddCmdDataValidator = DataValidator
                .forData(userAddCmd)
                .addValidator(userNameUniqeValidator)
                .addValidator(emailUniqeValidator);

        return new User();
    }
}
