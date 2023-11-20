package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.app.DataValidator;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.repository.UserRepository;
import io.vavr.control.Either;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class UserDeleteCmdExe {

    private final UserRepository userRepository;

    public Integer execute(Integer id) {
        DataValidator dataValidator = DataValidator
                .forData(id)
                .addValidator(i -> {
                    // TODO check user with roles

                    return Either.left(Boolean.TRUE);
                })
                ;

        Assert.isTrue(dataValidator.validateData(), dataValidator.getErrorMessage());

        return userRepository.delete(id);
    }
}
