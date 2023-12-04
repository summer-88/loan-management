package com.lipalater.loan.domain.common.enums;

import lombok.Getter;

@Getter
public enum StorageType {

    FILE_SYSTEM(1), S3(2);

    private final Integer value;

    StorageType(final Integer value) {
        this.value = value;
    }
}
