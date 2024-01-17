package com.lipalater.loan.dto.group.enums;

import lombok.Getter;

/**
 * Enum representation of grouping type status states.
 */
@Getter
public enum GroupingTypeStatus {

    INVALID(0, "groupingStatusType.invalid"), //
    PENDING(100, "groupingStatusType.pending"), //
    ACTIVE(300, "groupingStatusType.active"), //
    TRANSFER_IN_PROGRESS(303, "clientStatusType.transfer.in.progress"), //
    TRANSFER_ON_HOLD(304, "clientStatusType.transfer.on.hold"), //
    CLOSED(600, "groupingStatusType.closed");

    private final Integer value;
    private final String code;

    public static GroupingTypeStatus fromInt(final Integer statusValue) {
        return switch (statusValue) {
            case 100 -> GroupingTypeStatus.PENDING;
            case 300 -> GroupingTypeStatus.ACTIVE;
            case 303 -> GroupingTypeStatus.TRANSFER_IN_PROGRESS;
            case 304 -> GroupingTypeStatus.TRANSFER_ON_HOLD;
            case 600 -> GroupingTypeStatus.CLOSED;
            default -> GroupingTypeStatus.INVALID;
        };
    }

    GroupingTypeStatus(final Integer value, final String code) {
        this.value = value;
        this.code = code;
    }

    public boolean hasStateOf(final GroupingTypeStatus state) {
        return this.value.equals(state.getValue());
    }

    public boolean isPending() {
        return this.value.equals(GroupingTypeStatus.PENDING.getValue());
    }

    public boolean isActive() {
        return this.value.equals(GroupingTypeStatus.ACTIVE.getValue());
    }

    public boolean isClosed() {
        return this.value.equals(GroupingTypeStatus.CLOSED.getValue());
    }

    public boolean isTransferInProgress() {
        return this.value.equals(GroupingTypeStatus.TRANSFER_IN_PROGRESS.getValue());
    }

    public boolean isTransferOnHold() {
        return this.value.equals(GroupingTypeStatus.TRANSFER_ON_HOLD.getValue());
    }

    public boolean isUnderTransfer() {
        return isTransferInProgress() || isTransferOnHold();
    }
}
