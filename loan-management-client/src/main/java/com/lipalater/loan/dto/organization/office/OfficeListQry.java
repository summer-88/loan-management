package com.lipalater.loan.dto.organization.office;

import com.lipalater.loan.dto.shared.PageQuery;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OfficeListQry extends PageQuery {

  private String name;

  private Long parentId;
}
