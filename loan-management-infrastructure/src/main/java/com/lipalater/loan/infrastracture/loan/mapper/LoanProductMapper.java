package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanProduct;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.loan.product.LoanProductDTO;
import com.lipalater.loan.dto.loan.product.LoanProductSaveCmd;
import com.lipalater.loan.infrastracture.common.mapper.BaseMapper;
import com.lipalater.loan.infrastracture.loan.entity.LoanProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class LoanProductMapper extends
    BaseMapper<LoanProduct, LoanProductDTO, LoanProductEntity, LoanProductSaveCmd> {

}
