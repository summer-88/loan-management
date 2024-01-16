package com.lipalater.loan.migration.dto;

public class PageResult {

  private Integer totalFilteredRecords;
  private String pageItems;

  public Integer getTotalFilteredRecords() {
    return totalFilteredRecords;
  }

  public void setTotalFilteredRecords(Integer totalFilteredRecords) {
    this.totalFilteredRecords = totalFilteredRecords;
  }

  public String getPageItems() {
    return pageItems;
  }

  public void setPageItems(String pageItems) {
    this.pageItems = pageItems;
  }
}
