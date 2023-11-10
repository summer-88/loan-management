package com.lipalater.loan.dto.shared;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;

import java.io.Serial;
import java.util.ArrayList;
import java.util.List;

/**
 * Page Query Param
 *
 * @author Tony Xia
 */
public abstract class PageQuery extends Query {

    @Serial
    private static final long serialVersionUID = -5256717154048620026L;

    public static final String ASC = "ASC";

    public static final String DESC = "DESC";

    private static final int DEFAULT_PAGE_SIZE = 10;

    private int pageSize = DEFAULT_PAGE_SIZE;

    private int pageNumber = 0;

    private String orderBy;

    private String orderDirection = DESC;

    private List<OrderObject> orderObjectList = new ArrayList<>();

    public static class OrderObject {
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

    public int getPageNumber() {
        return Math.max(pageNumber, 0);
    }

    public PageQuery setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }

    public int getPageSize() {
        if (pageSize < 1) {
            pageSize = DEFAULT_PAGE_SIZE;
        }
        return pageSize;
    }

    public PageQuery setOrderObjectList(List<OrderObject> orderObjectList) {
        this.orderObjectList = orderObjectList;
        return this;
    }

    public List<OrderObject> getOrderObjectList() {
        if (CollUtil.isEmpty(orderObjectList)) {
            if (StrUtil.isNotBlank(orderBy)) {
                OrderObject orderObject = new OrderObject();
                orderObject.orderBy = orderBy;
                orderObject.orderDirection = orderDirection;
                orderObjectList.add(orderObject);
            }
        }

        return orderObjectList;
    }

    public PageQuery setPageSize(int pageSize) {
        if (pageSize < 1) {
            pageSize = DEFAULT_PAGE_SIZE;
        }
        this.pageSize = pageSize;
        return this;
    }

    public int getOffset() {
        return getPageNumber() * getPageSize();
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

    public boolean isAsc(){
        return ASC.equalsIgnoreCase(orderDirection);
    }

}
