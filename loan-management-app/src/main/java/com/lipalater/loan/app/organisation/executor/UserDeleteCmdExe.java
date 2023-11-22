package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.domain.organisation.repository.UserRepository;
import com.lipalater.loan.domain.organisation.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Component
public class UserDeleteCmdExe {

    private final UserRepository userRepository;

    private final UserRoleRepository userRoleRepository;

    @Transactional(rollbackFor = Exception.class)
    public Integer execute(Integer id) {

        // TODO check user with roles

        userRepository.delete(id);
        userRoleRepository.deleteByUserId(id);
        return id;
    }
}
