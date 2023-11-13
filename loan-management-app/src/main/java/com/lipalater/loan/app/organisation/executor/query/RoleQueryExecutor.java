package com.lipalater.loan.app.organisation.executor.query;

import com.lipalater.loan.domain.loan.model.Product;
import com.lipalater.loan.domain.organisation.handler.RoleService;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.dto.organization.RoleDTO;
import com.lipalater.loan.dto.organization.RoleListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.organisation.mapper.RoleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleQueryExecutor {

    private final RoleService roleService;

    private final RoleMapper roleMapper;

    public SingleResponse<RoleDTO> execute(Integer id) {
        Role role = roleService.findById(id);
        return SingleResponse.of(roleMapper.toDTO(role));
    }

    public PageResponse<RoleDTO> list(RoleListQry roleListQry) {
        PageResponse<Role> pageResponse = roleService.findAll(roleListQry);
        return PageResponse.of(roleMapper.toDTOList(pageResponse.getData()), pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
    }
}
