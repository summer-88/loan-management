package com.lipalater.loan.infrastructure.loan.convert;

import com.lipalater.loan.dto.product.loan.enums.PaymentAllocationType;
import com.lipalater.loan.infrastructure.common.convert.GenericEnumListConverter;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.util.List;


@Converter(autoApply = true)
public class AllocationTypeListConverter extends GenericEnumListConverter<PaymentAllocationType>
    implements AttributeConverter<List<PaymentAllocationType>, String> {

  public AllocationTypeListConverter() {
    super(PaymentAllocationType.class);
  }

  @Override
  public boolean isUnique() {
    return true;
  }

}
