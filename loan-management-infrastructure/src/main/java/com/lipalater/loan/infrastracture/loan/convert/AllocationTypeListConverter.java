package com.lipalater.loan.infrastracture.loan.convert;

import com.lipalater.loan.dto.loan.product.enums.PaymentAllocationType;
import com.lipalater.loan.infrastracture.common.convert.GenericEnumListConverter;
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
