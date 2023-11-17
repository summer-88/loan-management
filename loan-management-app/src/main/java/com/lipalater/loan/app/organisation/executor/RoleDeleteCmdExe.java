package com.lipalater.loan.app.organisation.executor;

import com.lipalater.loan.app.DataValidator;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.vavr.control.Either;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class RoleDeleteCmdExe {

    private final RoleRepository roleRepository;

    public SingleResponse<Result> execute(Integer id) {
        DataValidator dataValidator = DataValidator
                .forData(id)
                .addValidator(i -> {
                    // TODO check user with roles

                    return Either.left(Boolean.TRUE);
                })
                ;

        Assert.isTrue(dataValidator.validateData(), dataValidator.getErrorMessage());

        return SingleResponse.of(Result.builder().resourceId(roleRepository.delete(id)).build());
    }
}
