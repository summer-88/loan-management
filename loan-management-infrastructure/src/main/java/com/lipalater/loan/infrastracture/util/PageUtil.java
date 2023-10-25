package com.lipalater.loan.infrastracture.util;

import cn.hutool.core.util.StrUtil;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.List;

@Component
public class PageUtil {

    public PageRequest getPageRequest(PageQuery pageQuery) {
        PageRequest pageRequest =  PageRequest.of(pageQuery.getPageNumber(), pageQuery.getPageSize());
        if (StrUtil.isNotBlank(pageQuery.getOrderBy())) {
            pageRequest = pageRequest.withSort(pageQuery.isAsc() ? Sort.Direction.ASC : Sort.Direction.DESC, pageQuery.getOrderBy());
        }

        return pageRequest;
    }

    public <T extends Serializable> PageResponse<T> getPageResponse(Page page, List<T> data) {
        return PageResponse.of(data, Integer.parseInt(String.valueOf(page.getTotalElements())), page.getSize(), page.getNumber() + 1);
    }
}
