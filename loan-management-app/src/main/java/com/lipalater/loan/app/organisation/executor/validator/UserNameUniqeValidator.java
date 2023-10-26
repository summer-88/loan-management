package com.lipalater.loan.app.organisation.executor.validator;

import com.lipalater.loan.app.Validator;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.dto.UserAddCmd;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserNameUniqeValidator implements Validator<UserAddCmd> {
    private final UserRepository userRepository;
    @Override
    public boolean validate(UserAddCmd data) {
        return userRepository.findByUserName(data.getUserName()).isEmpty();
    }
    @Override
    public String errorMessage() {
        return "User name already exists";
    }
}
