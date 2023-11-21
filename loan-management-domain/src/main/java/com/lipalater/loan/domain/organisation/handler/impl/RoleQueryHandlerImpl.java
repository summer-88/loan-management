package com.lipalater.loan.domain.organisation.handler.impl;

import com.lipalater.loan.domain.organisation.handler.RoleQueryHandler;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class RoleQueryHandlerImpl implements RoleQueryHandler {

    private final RoleRepository roleRepository;

    @Override
    public Role findById(Integer id) {
        return roleRepository.find(id).orElse(null);
    }

    @Override
    public PageResponse<Role> findAll(RoleListQry roleListQry) {
        return roleRepository.findAll(roleListQry);
    }

    @Override
    public List<Role> findList(RoleListQry roleListQry) {
        return roleRepository.findList(roleListQry);
    }
}
