package com.lipalater.loan.app.organisation.executor.query;

import com.lipalater.loan.domain.organisation.handler.RoleQueryHandler;
import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.dto.organization.role.RoleListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class RoleQueryExecutor {

    private final RoleQueryHandler roleQueryHandler;

    public Role execute(Integer id) {
        return roleQueryHandler.findById(id);
    }

    public PageResponse<Role> page(RoleListQry roleListQry) {
        return roleQueryHandler.findAll(roleListQry);
    }

    public List<Role> list(RoleListQry roleListQry) {
        return roleQueryHandler.findList(roleListQry);
    }
}
