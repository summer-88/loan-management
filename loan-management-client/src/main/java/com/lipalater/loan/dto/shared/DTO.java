package com.lipalater.loan.dto.shared;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

/**
 * Data Transfer object, including Command, Query and Response,
 * Command and Query is CQRS concept.
 *
 * @author Tony Xia
 *
 */
public abstract class DTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 4480859987917236469L;

    private Instant createdAt;

    private Instant updatedAt;

    private String createdBy;

    private String updatedBy;

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Long getCreateTime() {
        return this.createdAt.toEpochMilli();
    }

    public Long getUpdateTime() {
        return this.updatedAt.toEpochMilli();
    }
}
