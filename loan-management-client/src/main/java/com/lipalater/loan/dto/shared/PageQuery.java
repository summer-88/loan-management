package com.lipalater.loan.dto.shared;

import java.io.Serial;

/**
 * Page Query Param
 *
 * @author jacky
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
