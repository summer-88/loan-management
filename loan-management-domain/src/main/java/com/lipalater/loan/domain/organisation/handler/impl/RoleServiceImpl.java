package com.lipalater.loan.domain.organisation.handler.impl;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.handler.RoleService;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.organisation.repository.RoleRepository;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public SingleResponse<Role> findById(Integer id) {
        return SingleResponse.of(roleRepository.find(id).orElseThrow(() -> ExceptionFactory.notFound("role", id)));
    }

    @Override
    public SingleResponse<Role> findByName(String name) {
        return SingleResponse.of(roleRepository.findByNameIgnoreCase(name));
    }

    @Override
    public SingleResponse<Integer> save(Role role) {
        return SingleResponse.of(roleRepository.save(role).getId());
    }

    @Override
    public SingleResponse<Integer> delete(Integer id) {
        return SingleResponse.of(roleRepository.delete(id));
    }

    @Override
    public PageResponse<Role> findAll(RoleListQry roleListQry) {
        return roleRepository.findAll(roleListQry);
    }
}
