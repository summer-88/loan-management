package com.lipalater.loan.dto.accounting.glclosure;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GLClosureListQry extends PageQuery {

  private Long officeId;
}
