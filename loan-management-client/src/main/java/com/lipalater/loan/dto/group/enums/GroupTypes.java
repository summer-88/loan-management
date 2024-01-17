package com.lipalater.loan.dto.group.enums;

import lombok.Getter;

@Getter
public enum GroupTypes {

    INVALID(0L, "lendingStrategy.invalid", "invalid"), //
    CENTER(1L, "groupTypes.center", "center"), //
    GROUP(2L, "groupTypes.group", "group"); //

    private final Long id;
    private final String code;
    private final String value;

    GroupTypes(final Long id, final String code, final String value) {
        this.id = id;
        this.code = code;
        this.value = value;
    }

    public static GroupTypes fromInt(final int i) {
        return switch (i) {
            case 1 -> GroupTypes.CENTER;
            case 2 -> GroupTypes.GROUP;
            default -> GroupTypes.INVALID;
        };
    }

}
