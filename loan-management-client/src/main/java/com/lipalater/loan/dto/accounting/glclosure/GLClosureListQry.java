package com.lipalater.loan.dto.accounting.glclosure;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Data;

@Data
public class GLClosureListQry extends PageQuery {

  private Long officeId;
}
