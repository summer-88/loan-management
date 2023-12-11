package com.lipalater.loan.dto.shared;

import com.alibaba.excel.annotation.ExcelIgnore;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.Optional;

/**
 * Data Transfer object, including Command, Query and Response, Command and Query is CQRS concept.
 *
 * @author Tony Xia
 */
public abstract class DTO implements Serializable {

  @Serial
  private static final long serialVersionUID = 4480859987917236469L;

  @ExcelIgnore
  private Long id;

  @ExcelIgnore
  private Instant createdAt;

  @ExcelIgnore
  private Instant updatedAt;

  @ExcelIgnore
  private String createdBy;

  @ExcelIgnore
  private String updatedBy;

  public void setCreatedAt(Instant createdAt) {
    this.createdAt = createdAt;
  }

  public void setUpdatedAt(Instant updatedAt) {
    this.updatedAt = updatedAt;
  }

  public Long getCreateTime() {
    return Optional.ofNullable(createdAt).map(Instant::toEpochMilli).orElse(null);
  }

  public Long getUpdateTime() {
    return Optional.ofNullable(updatedAt).map(Instant::toEpochMilli).orElse(null);
  }

  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public void setCreatedBy() {
    this.createdBy = createdBy;
  }

  public String getUpdatedBy() {
    return updatedBy;
  }

  public void setUpdatedBy(String updatedBy) {
    this.updatedBy = updatedBy;
  }

  public void setUpdatedBy() {
    this.updatedBy = updatedBy;
  }

  public Long getId() {
    return this.id;
  }

  public void setId(Long id) {
    this.id = id;
  }
}
