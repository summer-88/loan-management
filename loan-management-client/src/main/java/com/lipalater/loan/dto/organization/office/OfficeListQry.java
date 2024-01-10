package com.lipalater.loan.dto.organization.office;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OfficeListQry extends PageQuery {

  private String name;

  private Long parentId;
}
