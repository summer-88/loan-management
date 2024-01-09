package com.lipalater.loan.infrastructure.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

@Component
public class PageUtils {

  public PageRequest getPageRequest(PageQuery pageQuery) {
    PageRequest pageRequest;

    if (CollUtil.isNotEmpty(pageQuery.getOrderByJSONArray())) {
      List<Sort.Order> sortList = new ArrayList<>();
      JSONArray jsonArray = pageQuery.getOrderByJSONArray();
      for (int i = 0; i < jsonArray.size(); i++) {
        JSONObject jsonObject = jsonArray.getJSONObject(i);
        sortList.add(
            new Sort.Order(Sort.Direction.fromString(jsonObject.getStr("orderDirection")),
                jsonObject.getStr("orderBy")));
      }

      pageRequest = PageRequest.of(pageQuery.getPageIndex(), pageQuery.getPageSize(),
          Sort.by(sortList));
    } else {
      pageRequest = PageRequest.of(pageQuery.getPageIndex(), pageQuery.getPageSize());
    }

    return pageRequest;
  }

  public <T extends Serializable> PageResponse<T> getPageResponse(Page page, List<T> data) {
    return PageResponse.of(data, Integer.parseInt(String.valueOf(page.getTotalElements())),
        page.getSize(), page.getNumber() + 1);
  }

  public <T extends Serializable> PageResponse<T> getPageResponse(Page<T> page) {
    return PageResponse.of(page.getContent(), (int) page.getTotalElements(),
        page.getSize(), page.getNumber() + 1);
  }
}
