package com.lipalater.loan.migration.callback;

import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.infrastructure.organisation.repository.UserJpaRepository;
import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.UserDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Component
@DtoCallback(entity = "user")
public class UserCallback implements Callback<UserDTO> {

    private final Logger logger = LoggerFactory.getLogger(UserCallback.class);

    @Resource
    private UserJpaRepository userJpaRepository;

    @Override
    public void process(List<UserDTO> data) {
        logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));
        userJpaRepository.saveAll(data.stream().map(dto -> {
            User user = new User();
            user.setId(( long ) dto.getId());
            user.setEmail(dto.getEmail());
            user.setUserName(dto.getUsername());
            user.setFirstName(dto.getFirstname());
            user.setLastName(dto.getLastname());
            return user;
        }).collect(Collectors.toList()));
    }
}
