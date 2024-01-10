package com.lipalater.loan.dto.customer.info;

import com.lipalater.loan.dto.shared.PageQuery;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class CustomerListQry extends PageQuery {

  @Serial
  private static final long serialVersionUID = -4885298185734829886L;

  private Long id;

  private String displayName;

  private String phoneNumber;

  private String email;
}
