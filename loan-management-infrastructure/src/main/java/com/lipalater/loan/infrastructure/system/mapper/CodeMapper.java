package com.lipalater.loan.infrastructure.system.mapper;

import com.lipalater.loan.domain.system.model.Code;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.system.code.CodeDTO;
import com.lipalater.loan.dto.system.code.CodeSaveCommand;
import com.lipalater.loan.dto.system.code.PostCodeRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import com.lipalater.loan.infrastructure.system.entity.CodeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class CodeMapper extends
    BaseMapper<Code, CodeDTO, CodeEntity, CodeSaveCommand> {

  public abstract Code postRequestToDomain(PostCodeRequest request);
}
