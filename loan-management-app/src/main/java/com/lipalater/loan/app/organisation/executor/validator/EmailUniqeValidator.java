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
public class EmailUniqeValidator implements Validator<UserAddCmd> {
    private final UserRepository userRepository;
    @Override
    public boolean validate(UserAddCmd data) {
        return userRepository.findByEmail(data.getEmail()).isEmpty();
    }

    @Override
    public String errorMessage() {
        return "Email already exists";
    }
}
