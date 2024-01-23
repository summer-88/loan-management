package com.lipalater.loan.dto.tax.data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Collection;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TaxGroupData implements Serializable {

  @Serial
  private static final long serialVersionUID = -8903163741716729598L;

  private final Long id;

  private final String name;

  private final Collection<TaxGroupMappingsData> taxAssociations;

  private final Collection<TaxComponentData> taxComponents;

}
