package com.lipalater.loan.infrastructure.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.loan.paymenttype.PaymentTypeDTO;
import com.lipalater.loan.dto.loan.paymenttype.PaymentTypeSaveCmd;
import com.lipalater.loan.dto.loan.paymenttype.PostPaymentTypeRequest;
import com.lipalater.loan.dto.loan.paymenttype.PutPaymentTypeRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.organisation.entity.PaymentTypeEntity;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(config = MapstructMapperConfig.class, uses = {UserIdNameHandler.class})
public abstract class PaymentTypeMapper extends
    BaseMapper<PaymentType, PaymentTypeDTO, PaymentTypeEntity, PaymentTypeSaveCmd> {

  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Override
  public abstract PaymentType cmdToDomain(PaymentTypeSaveCmd paymentTypeSaveCmd);

  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "id", ignore = true)
  public abstract PaymentType postRequestToDomain(PostPaymentTypeRequest request);

  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "id", ignore = true)
  public abstract PaymentType putRequestToDomain(PutPaymentTypeRequest request);

  @Override
  public abstract PaymentType toDomain(PaymentTypeEntity entity);

  @Override
  public abstract List<PaymentType> toDomainList(List<PaymentTypeEntity> entities);

  @Override
  @Named("toEntity")
  public abstract PaymentTypeEntity toEntity(PaymentType domain);

  @Override
  public abstract PaymentTypeDTO toDTO(PaymentType domain);

  @Override
  public abstract List<PaymentTypeDTO> toDTOList(List<PaymentType> domains);
}
