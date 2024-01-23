package com.lipalater.loan.dto.customer.enums;

import lombok.Getter;

@Getter
public enum CustomerStatus {

  INVALID(0, "clientStatusType.invalid"), //
  PENDING(100, "clientStatusType.pending"), //
  ACTIVE(300, "clientStatusType.active"), //
  TRANSFER_IN_PROGRESS(303, "clientStatusType.transfer.in.progress"), //
  TRANSFER_ON_HOLD(304, "clientStatusType.transfer.on.hold"), //
  CLOSED(600, "clientStatusType.closed"),
  REJECTED(700, "clientStatusType.rejected"),
  WITHDRAWN(800, "clientStatusType.withdraw");

  private final Integer value;
  private final String code;

  public static CustomerStatus fromInt(final Integer statusValue) {
    return switch (statusValue) {
      case 100 -> CustomerStatus.PENDING;
      case 300 -> CustomerStatus.ACTIVE;
      case 303 -> CustomerStatus.TRANSFER_IN_PROGRESS;
      case 304 -> CustomerStatus.TRANSFER_ON_HOLD;
      case 600 -> CustomerStatus.CLOSED;
      case 700 -> CustomerStatus.REJECTED;
      case 800 -> CustomerStatus.WITHDRAWN;
      default -> CustomerStatus.INVALID;
    };
  }

  public static CustomerStatus fromString(final String clientString) {

    CustomerStatus clientStatus = CustomerStatus.INVALID;

    if (clientString.equalsIgnoreCase(CustomerStatus.PENDING.toString())) {
      clientStatus = CustomerStatus.PENDING;
    } else if (clientString.equalsIgnoreCase(CustomerStatus.ACTIVE.toString())) {
      clientStatus = CustomerStatus.ACTIVE;
    } else if (clientString.equalsIgnoreCase(CustomerStatus.TRANSFER_IN_PROGRESS.toString())) {
      clientStatus = CustomerStatus.TRANSFER_IN_PROGRESS;
    } else if (clientString.equalsIgnoreCase(CustomerStatus.WITHDRAWN.toString())) {
      clientStatus = CustomerStatus.WITHDRAWN;
    } else if (clientString.equalsIgnoreCase(CustomerStatus.CLOSED.toString())) {
      clientStatus = CustomerStatus.CLOSED;
    } else if (clientString.equalsIgnoreCase(CustomerStatus.TRANSFER_ON_HOLD.toString())) {
      clientStatus = CustomerStatus.TRANSFER_ON_HOLD;
    } else if (clientString.equalsIgnoreCase(CustomerStatus.REJECTED.toString())) {
      clientStatus = CustomerStatus.REJECTED;
    }

    return clientStatus;
  }

  CustomerStatus(final Integer value, final String code) {
    this.value = value;
    this.code = code;
  }

  public boolean hasStateOf(final CustomerStatus state) {
    return this.value.equals(state.getValue());
  }

  public boolean isPending() {
    return this.value.equals(CustomerStatus.PENDING.getValue());
  }

  public boolean isActive() {
    return this.value.equals(CustomerStatus.ACTIVE.getValue());
  }

  public boolean isClosed() {
    return this.value.equals(CustomerStatus.CLOSED.getValue());
  }

  public boolean isRejected() {
    return this.value.equals(CustomerStatus.REJECTED.getValue());
  }

  public boolean isWithdrawn() {
    return this.value.equals(CustomerStatus.WITHDRAWN.getValue());
  }

  public boolean isTransferInProgress() {
    return this.value.equals(CustomerStatus.TRANSFER_IN_PROGRESS.getValue());
  }

  public boolean isTransferOnHold() {
    return this.value.equals(CustomerStatus.TRANSFER_ON_HOLD.getValue());
  }

  public boolean isUnderTransfer() {
    return isTransferInProgress() || isTransferOnHold();
  }
}
