package com.lipalater.loan.infrastructure.accounting.mapper;

import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureDTO;
import com.lipalater.loan.dto.accounting.glclosure.PostGLClosureRequest;
import com.lipalater.loan.dto.accounting.glclosure.PutGLClosureRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class GLClosureMapper extends
    BaseMapper<GLClosure, GLClosureDTO> {

  public abstract GLClosure postRequestToDomain(PostGLClosureRequest request);

  public abstract GLClosure putRequestToDomain(PutGLClosureRequest request);
}
