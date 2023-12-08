package com.lipalater.loan.infrastracture.customer.mapper;

import com.lipalater.loan.domain.customer.model.CustomerBlacklist;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.customer.blacklist.CustomerBlacklistDTO;
import com.lipalater.loan.dto.customer.blacklist.CustomerBlacklistSaveCmd;
import com.lipalater.loan.infrastracture.common.mapper.BaseMapper;
import com.lipalater.loan.infrastracture.customer.entity.CustomerBlacklistEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class CustomerBlacklistMapper extends
    BaseMapper<CustomerBlacklist, CustomerBlacklistDTO, CustomerBlacklistEntity, CustomerBlacklistSaveCmd> {

}
