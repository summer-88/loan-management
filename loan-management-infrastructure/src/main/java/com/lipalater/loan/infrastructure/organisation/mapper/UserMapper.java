package com.lipalater.loan.infrastructure.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.organization.user.PostUserRequest;
import com.lipalater.loan.dto.organization.user.PutUserRequest;
import com.lipalater.loan.dto.organization.user.UserDTO;
import com.lipalater.loan.dto.organization.user.UserDetailDTO;
import com.lipalater.loan.dto.organization.user.data.UserData;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(config = MapstructMapperConfig.class, uses = {OfficeMapper.class, StaffMapper.class})
public interface UserMapper {

  @Named("toDTO")
  UserDTO toDTO(User user);

  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  UserDTO toDTO(UserData userData);

  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "roles", ignore = true)
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "staff", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.organisation.model.Staff.class, request.getStaffId()))")
  @Mapping(target = "office", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.organisation.model.Office.class, request.getOfficeId()))")
  @Mapping(target = "status", expression = "java(com.lipalater.loan.dto.organization.user.enums.UserStatus.ACTIVE)")
  User postRequestToDomain(PostUserRequest request);

  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "roles", ignore = true)
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "staff", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.organisation.model.Staff.class, request.getStaffId()))")
  @Mapping(target = "office", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.organisation.model.Office.class, request.getOfficeId()))")
  @Mapping(target = "status", expression = "java(com.lipalater.loan.dto.organization.user.enums.UserStatus.ACTIVE)")
  User putRequestToDomain(PutUserRequest request);

  @IterableMapping(qualifiedByName = "toDTO")
  List<UserDTO> toDTOList(List<User> userList);

  @Named("toDetail")
  UserDetailDTO toDetail(User user);

  @IterableMapping(qualifiedByName = "toDetail")
  List<UserDetailDTO> toDetailList(List<User> userList);
}
