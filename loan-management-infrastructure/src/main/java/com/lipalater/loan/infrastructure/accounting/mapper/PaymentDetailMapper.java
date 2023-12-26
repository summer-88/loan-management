package com.lipalater.loan.infrastructure.accounting.mapper;

import com.lipalater.loan.domain.accounting.model.PaymentDetail;
import com.lipalater.loan.infrastructure.accounting.entity.PaymentDetailEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PaymentDetailMapper {

  @Named("toDomain")
  PaymentDetail toDomain(PaymentDetailEntity paymentDetailEntity);

  PaymentDetailEntity toEntity(PaymentDetail paymentDetail);
}
