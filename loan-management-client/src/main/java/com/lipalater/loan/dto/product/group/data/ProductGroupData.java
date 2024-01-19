package com.lipalater.loan.dto.product.group.data;

import com.lipalater.loan.dto.loan.enums.GroupType;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductGroupData implements Serializable {

  @Serial
  private static final long serialVersionUID = 3647883624203389187L;

  private Long id;

  private GroupType type;

  private String name;

  private Integer hierarchy;
}
