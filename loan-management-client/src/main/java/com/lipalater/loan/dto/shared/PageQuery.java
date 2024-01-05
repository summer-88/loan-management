package com.lipalater.loan.dto.shared;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import java.io.Serial;

/**
 * Page Query Param
 *
 * @author Tony Xia
 */
public class PageQuery extends Query {

  public static final String ASC = "ASC";
  public static final String DESC = "DESC";
  @Serial
  private static final long serialVersionUID = -5256717154048620026L;
  private static final int DEFAULT_PAGE_SIZE = 10;

  private int pageSize = DEFAULT_PAGE_SIZE;

  private int pageIndex = 0;

  private String orderBy = "updatedAt";

  private String orderDirection = DESC;

  private String orderByList;

  public int getPageIndex() {
    return Math.max(pageIndex - 1, 0);
  }

  public PageQuery setPageIndex(int pageIndex) {
    this.pageIndex = pageIndex;
    return this;
  }

  public int getPageSize() {
    if (pageSize < 1) {
      pageSize = DEFAULT_PAGE_SIZE;
    }
    return pageSize;
  }

  public PageQuery setPageSize(int pageSize) {
    if (pageSize < 1) {
      pageSize = DEFAULT_PAGE_SIZE;
    }
    this.pageSize = pageSize;
    return this;
  }

  public String getOrderByList() {
    return orderByList;
  }

  public JSONArray getOrderByJSONArray() {
    JSONArray jsonArray = new JSONArray();
    if (CharSequenceUtil.isBlank(orderByList) && CharSequenceUtil.isNotBlank(orderBy)) {
      JSONObject orderObject = new JSONObject();
      orderObject.set("orderBy", orderBy);
      orderObject.set("orderDirection", orderDirection);
      jsonArray.add(orderObject);
    }

    if (CharSequenceUtil.isNotBlank(orderByList)) {
      jsonArray = JSONUtil.parseArray(orderByList);
    }

    return jsonArray;
  }

  public PageQuery setOrderByList(String orderByList) {
    this.orderByList = orderByList;
    return this;
  }

  public int getOffset() {
    return getPageIndex() * getPageSize();
  }

  public String getOrderBy() {
    return orderBy;
  }

  public PageQuery setOrderBy(String orderBy) {
    this.orderBy = orderBy;
    return this;
  }

  public String getOrderDirection() {
    return orderDirection;
  }

  public PageQuery setOrderDirection(String orderDirection) {
    if (ASC.equalsIgnoreCase(orderDirection) || DESC.equalsIgnoreCase(orderDirection)) {
      this.orderDirection = orderDirection;
    }
    return this;
  }

  public boolean isAsc() {
    return ASC.equalsIgnoreCase(orderDirection);
  }
}
