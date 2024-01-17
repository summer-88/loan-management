package com.lipalater.loan.migration.callback;

import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.organization.user.enums.UserStatus;
import com.lipalater.loan.infrastructure.organisation.repository.UserJpaRepository;
import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.UserDTO;
import com.lipalater.loan.migration.dto.UserDetailDTO;
import com.lipalater.loan.migration.retrofit.RetrofitService;
import com.lipalater.loan.migration.util.FastjsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Component
@DtoCallback(entity = "user")
public class UserCallback implements Callback<UserDTO> {

    private final Logger logger = LoggerFactory.getLogger(UserCallback.class);

    @Resource
    private RetrofitService retrofitService;

    @Resource
    private UserJpaRepository userJpaRepository;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void process(List<UserDTO> data) {
        logger.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));

        for (UserDTO datum : data) {
            String json = retrofitService.queryUserDetail(datum.getId());
            UserDetailDTO dto = FastjsonUtil.json2bean(json, UserDetailDTO.class);

            User user = new User();

            user.setId(( long ) dto.getId());
            user.setUserName(dto.getUsername());
            user.setFirstName(dto.getFirstname());
            user.setLastName(dto.getLastname());
            user.setEmail(dto.getEmail());

            if (dto.getOfficeId() > 0) {
                Office office = new Office();
                office.setId(( long ) dto.getOfficeId());
                office.setName(dto.getOfficeName());
                user.setOffice(office);
            }

            if (dto.getSelectedRoles() != null && !dto.getSelectedRoles().isEmpty()) {
                user.setRoles(dto.getSelectedRoles().stream().map(sr -> {
                    Role role = new Role();
                    role.setName(sr.getName());
                    role.setId(( long ) sr.getId());
                    return role;
                }).collect(Collectors.toList()));
            }

            user.setPassword("66668888");
            user.setStatus(UserStatus.ACTIVE);

            user.setUpdatedAt(Instant.now());
            user.setCreatedAt(Instant.now());
            user.setCreatedBy(1L);
            user.setUpdatedBy(1L);

            userJpaRepository.save(user);
        }
    }
}
