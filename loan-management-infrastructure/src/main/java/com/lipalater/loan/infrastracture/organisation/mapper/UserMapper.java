package com.lipalater.loan.infrastracture.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.organization.user.UserDTO;
import com.lipalater.loan.dto.organization.user.UserDetailDTO;
import com.lipalater.loan.dto.organization.user.UserSaveCmd;
import com.lipalater.loan.infrastracture.organisation.entity.UserEntity;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

  @Named("toDomain")
  User toDomain(UserEntity userEntity);

  @IterableMapping(qualifiedByName = "toDomain")
  List<User> toDomainList(List<UserEntity> entities);

  UserEntity toEntity(User user);

  @Named("toDTO")
  @Mapping(target = "status", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(user.getStatus()))")
  UserDTO toDTO(User user);

  @Mapping(target = "staff", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.organisation.model.Staff.class, userSaveCmd.getStaffId()))")
  @Mapping(target = "office", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.organisation.model.Office.class, userSaveCmd.getOfficeId()))")
  @Mapping(target = "status", expression = "java(com.lipalater.loan.domain.organisation.enums.UserStatus.ACTIVE)")
  User cmdToDomain(UserSaveCmd userSaveCmd);

  @IterableMapping(qualifiedByName = "toDTO")
  List<UserDTO> toDTOList(List<User> userList);

  @Named("toDetail")
  @Mapping(target = "status", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(user.getStatus()))")
  UserDetailDTO toDetail(User user);

  @IterableMapping(qualifiedByName = "toDetail")
  List<UserDetailDTO> toDetailList(List<User> userList);
}
