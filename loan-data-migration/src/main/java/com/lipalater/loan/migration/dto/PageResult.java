package com.lipalater.loan.migration.dto;

public class PageResult {

    private Integer totalFilteredRecords;
    private String pageItems;

    public Integer getTotalFilteredRecords() {
        return totalFilteredRecords;
    }

    public void setPageItems(String pageItems) {
        this.pageItems = pageItems;
    }

    public String getPageItems() {
        return pageItems;
    }

    public void setTotalFilteredRecords(Integer totalFilteredRecords) {
        this.totalFilteredRecords = totalFilteredRecords;
    }
}
