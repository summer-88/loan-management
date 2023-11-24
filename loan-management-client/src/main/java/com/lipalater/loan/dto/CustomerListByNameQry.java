package com.lipalater.loan.dto;

import com.lipalater.loan.dto.shared.Query;
import java.io.Serial;
import lombok.Data;
import lombok.EqualsAndHashCode;


@Data
@EqualsAndHashCode(callSuper = true)
public class CustomerListByNameQry extends Query {

  @Serial
  private static final long serialVersionUID = -4885298185734829886L;

  private String name;
}
