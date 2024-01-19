package com.lipalater.loan.dto.tax.data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TaxGroupMappingsData implements Serializable {

  @Serial
  private static final long serialVersionUID = -6731716375753785324L;

  private final Long id;

  private final TaxComponentData taxComponent;

  private final LocalDate startDate;

  private final LocalDate endDate;
}
