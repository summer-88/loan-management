package com.lipalater.loan.infrastructure.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.loan.paymenttype.PaymentTypeDTO;
import com.lipalater.loan.dto.loan.paymenttype.PostPaymentTypeRequest;
import com.lipalater.loan.dto.loan.paymenttype.PutPaymentTypeRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapstructMapperConfig.class, uses = {UserIdNameHandler.class})
public abstract class PaymentTypeMapper extends
    BaseMapper<PaymentType, PaymentTypeDTO> {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  public abstract PaymentType postRequestToDomain(PostPaymentTypeRequest request);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  public abstract PaymentType putRequestToDomain(PutPaymentTypeRequest request);

  @Override
  public abstract PaymentTypeDTO toDTO(PaymentType domain);

  @Override
  public abstract List<PaymentTypeDTO> toDTOList(List<PaymentType> domains);
}
