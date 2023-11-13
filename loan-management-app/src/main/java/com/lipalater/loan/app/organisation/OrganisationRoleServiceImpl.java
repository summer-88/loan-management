package com.lipalater.loan.app.organisation;

import com.lipalater.loan.api.OrganizationRoleService;
import com.lipalater.loan.app.organisation.executor.RoleDeleteCmdExe;
import com.lipalater.loan.app.organisation.executor.RoleSaveCmdExe;
import com.lipalater.loan.app.organisation.executor.query.RoleQueryExecutor;
import com.lipalater.loan.dto.LoanProductListQry;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.LoanProductDTO;
import com.lipalater.loan.dto.organization.RoleDTO;
import com.lipalater.loan.dto.organization.RoleListQry;
import com.lipalater.loan.dto.organization.RoleSaveCmd;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class OrganisationRoleServiceImpl implements OrganizationRoleService {

    private final RoleSaveCmdExe roleSaveCmdExe;

    private final RoleQueryExecutor roleQueryExecutor;

    private final RoleDeleteCmdExe roleDeleteCmdExe;

    @Override
    public SingleResponse<Result> saveRole(RoleSaveCmd roleSaveCmd) {
        return roleSaveCmdExe.execute(roleSaveCmd);
    }

    @Override
    public SingleResponse<RoleDTO> detail(Integer id) {
        return roleQueryExecutor.execute(id);
    }

    @Override
    public SingleResponse<Result> delete(Integer id) {
        return roleDeleteCmdExe.execute(id);
    }

    @Override
    public PageResponse<RoleDTO> list(RoleListQry roleListQry) {
        return roleQueryExecutor.list(roleListQry);
    }
}
