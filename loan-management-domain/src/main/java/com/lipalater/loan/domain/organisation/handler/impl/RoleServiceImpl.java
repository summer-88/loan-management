package com.lipalater.loan.domain.organisation.handler.impl;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.handler.RoleService;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.dto.organization.RoleListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public Role findById(Integer id) {
        return roleRepository.find(id).orElseThrow(() -> ExceptionFactory.notFound("role", id));
    }

    @Override
    public Role findByName(String name) {
        return roleRepository.findByNameIgnoreCase(name);
    }

    @Override
    public Integer save(Role role) {
        return roleRepository.save(role).getId();
    }

    @Override
    public Integer delete(Integer id) {
        return roleRepository.delete(id);
    }

    @Override
    public PageResponse<Role> findAll(RoleListQry roleListQry) {
        return roleRepository.findAll(roleListQry);
    }
}
