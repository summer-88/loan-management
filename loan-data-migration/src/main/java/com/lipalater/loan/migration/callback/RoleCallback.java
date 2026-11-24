package com.lipalater.loan.migration.callback;

import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.dto.data.CommonStatus;
import com.lipalater.loan.infrastructure.organisation.repository.RoleJpaRepository;
import com.lipalater.loan.migration.callback.core.Callback;
import com.lipalater.loan.migration.callback.core.DtoCallback;
import com.lipalater.loan.migration.dto.RoleDTO;
import com.lipalater.loan.migration.util.FastjsonUtil;
import java.time.Instant;
import java.util.List;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@DtoCallback(entity = "role")
@Slf4j
public class RoleCallback implements Callback<RoleDTO> {

  @Resource
  private RoleJpaRepository roleJpaRepository;

  @Transactional(rollbackFor = Exception.class)
  @Override
  public void process(List<RoleDTO> data) {
    log.warn("===>接收数据: {}", FastjsonUtil.bean2json(data));

    for (RoleDTO dto : data) {

      Role role = new Role();
      role.setId((long) dto.getId());
      role.setName(dto.getName());
      role.setDescription(dto.getDescription());
      role.setStatus(CommonStatus.ACTIVE);

      role.setUpdatedAt(Instant.now());
      role.setCreatedAt(Instant.now());
      role.setCreatedBy(1L);
      role.setUpdatedBy(1L);

      roleJpaRepository.save(role);
    }
  }
}
