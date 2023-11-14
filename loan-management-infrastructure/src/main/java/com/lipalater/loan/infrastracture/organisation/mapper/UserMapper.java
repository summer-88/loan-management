package com.lipalater.loan.infrastracture.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.data.UserDTO;
import com.lipalater.loan.infrastracture.organisation.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    User toDomain(UserEntity userEntity);

    UserEntity toEntity(User user);

    @Mapping(target = "officeId", source = "office.id")
    @Mapping(target = "staffId", source = "staff.id")
    UserDTO toDTO(User user);

}
