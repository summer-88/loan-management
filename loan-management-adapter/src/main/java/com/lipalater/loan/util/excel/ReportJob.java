package com.lipalater.loan.util.excel;

import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import java.io.Serializable;

@FunctionalInterface
public interface ReportJob<T extends Serializable, P extends PageQuery> {

  PageResponse<T> getPage(P params);
}
