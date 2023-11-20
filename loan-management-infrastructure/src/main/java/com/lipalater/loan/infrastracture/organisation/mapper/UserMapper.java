package com.lipalater.loan.infrastracture.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.data.UserDTO;
import com.lipalater.loan.dto.organization.user.UserSaveCmd;
import com.lipalater.loan.infrastracture.organisation.entity.UserEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    @Named("toDomain")
    User toDomain(UserEntity userEntity);

    @IterableMapping(qualifiedByName = "toDomain")
    List<User> toDomainList(List<UserEntity> entities);

    UserEntity toEntity(User user);

    @Named("toDTO")
    @Mapping(target = "officeId", source = "office.id")
    @Mapping(target = "staffId", source = "staff.id")
    @Mapping(ignore = true, target = "password")
    UserDTO toDTO(User user);

    @Mapping(target = "status" , expression ="java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.organisation.enums.UserStatus.class, userSaveCmd.getStatus()))")
    @Mapping(target = "office", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.organisation.model.Office.class, userSaveCmd.getOfficeId()))")
    User cmdToDomain(UserSaveCmd userSaveCmd);

    @IterableMapping(qualifiedByName = "toDTO")
    List<UserDTO> toDTOList(List<User> userList);
}
