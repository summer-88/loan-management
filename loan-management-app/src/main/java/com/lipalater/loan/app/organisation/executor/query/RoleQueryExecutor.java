package com.lipalater.loan.app.organisation.executor.query;

import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.dto.organization.role.RoleDTO;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.organisation.mapper.RoleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleQueryExecutor {

    private final RoleRepository roleRepository;

    private final RoleMapper roleMapper;

    public SingleResponse<RoleDTO> execute(Integer id) {
        return SingleResponse.of(roleMapper.toDTO(roleRepository.find(id).orElse(null)));
    }

    public PageResponse<RoleDTO> list(RoleListQry roleListQry) {
        PageResponse<Role> pageResponse = roleRepository.findAll(roleListQry);
        return PageResponse.of(roleMapper.toDTOList(pageResponse.getData()), pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
    }
}
