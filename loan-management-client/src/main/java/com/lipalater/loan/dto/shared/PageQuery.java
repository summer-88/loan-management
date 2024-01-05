package com.lipalater.loan.dto.shared;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.CharSequenceUtil;
import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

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

  private List<OrderObject> orderObjectList = new ArrayList<>();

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

  public List<OrderObject> getOrderObjectList() {
    if (CollUtil.isEmpty(orderObjectList) && CharSequenceUtil.isNotBlank(orderBy)) {
      OrderObject orderObject = new OrderObject();
      orderObject.orderBy = orderBy;
      orderObject.orderDirection = orderDirection;
      orderObjectList.add(orderObject);
    }

    return orderObjectList;
  }

  public PageQuery setOrderObjectList(List<OrderObject> orderObjectList) {
    this.orderObjectList = orderObjectList;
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

  public static class OrderObject implements Serializable {

    private String orderBy;

    private String orderDirection;

    public String getOrderBy() {
      return orderBy;
    }

    public void setOrderBy(String orderBy) {
      this.orderBy = orderBy;
    }

    public String getOrderDirection() {
      return orderDirection;
    }

    public void setOrderDirection(String orderDirection) {
      this.orderDirection = orderDirection;
    }
  }
}
