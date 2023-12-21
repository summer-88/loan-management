package com.lipalater.loan.domain.accounting.repository;

import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureListQry;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;

public interface GLClosureRepository extends BaseRepository<GLClosure, Long> {

  GLClosure findFirstByOfficeIdOrderByClosingDateDesc(Long officeId);

  List<GLClosure> findAll(GLClosureListQry glClosureListQry);

  PageResponse<GLClosure> getPage(GLClosureListQry glClosureListQry);
}
