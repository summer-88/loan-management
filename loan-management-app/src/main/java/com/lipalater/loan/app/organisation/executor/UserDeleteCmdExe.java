package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.domain.organisation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class UserDeleteCmdExe {

    private final UserRepository userRepository;

    public void execute(String ids) {

        // TODO check user with roles

        userRepository.deleteByIds(ids);
    }
}
