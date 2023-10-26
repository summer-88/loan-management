package com.lipalater.loan.infrastracture.util;

import cn.hutool.core.collection.CollUtil;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Component
public class PageUtils {

    public PageRequest getPageRequest(PageQuery pageQuery) {
        PageRequest pageRequest;

        if (CollUtil.isNotEmpty(pageQuery.getOrderObjectList())) {
            List<Sort.Order> sortList = new ArrayList<>();
            pageQuery.getOrderObjectList().forEach(o -> {
                sortList.add(new Sort.Order(Sort.Direction.fromString(o.getOrderDirection()), o.getOrderBy()));
            });

            pageRequest = PageRequest.of(pageQuery.getPageNumber(), pageQuery.getPageSize(), Sort.by(sortList));
        } else {
            pageRequest = PageRequest.of(pageQuery.getPageNumber(), pageQuery.getPageSize());
        }

        return pageRequest;
    }

    public <T extends Serializable> PageResponse<T> getPageResponse(Page page, List<T> data) {
        return PageResponse.of(data, Integer.parseInt(String.valueOf(page.getTotalElements())), page.getSize(), page.getNumber() + 1);
    }
}
