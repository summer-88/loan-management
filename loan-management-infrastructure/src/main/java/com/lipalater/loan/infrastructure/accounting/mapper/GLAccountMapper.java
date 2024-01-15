package com.lipalater.loan.infrastructure.accounting.mapper;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountDTO;
import com.lipalater.loan.dto.accounting.glaccount.PostGLAccountRequest;
import com.lipalater.loan.dto.accounting.glaccount.PutGLAccountRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class GLAccountMapper extends
    BaseMapper<GLAccount, GLAccountDTO> {

  public abstract GLAccount postRequestToDomain(PostGLAccountRequest request);

  public abstract GLAccount putRequestToDomain(PutGLAccountRequest request);
}
