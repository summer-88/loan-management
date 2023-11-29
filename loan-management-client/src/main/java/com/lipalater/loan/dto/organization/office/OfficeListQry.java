package com.lipalater.loan.dto.organization.office;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OfficeListQry extends PageQuery {
  private String name;

  private Integer parentId;
}
