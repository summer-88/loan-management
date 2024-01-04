package com.lipalater.loan.domain.calendar.exception;

import com.lipalater.loan.domain.exception.BaseException;

/**
 * A {@link RuntimeException} thrown when Calendar resources are not found.
 */
public class MeetingFrequencyMismatchException extends BaseException {

  public MeetingFrequencyMismatchException(final String postFix, final String defaultUserMessage,
      final Object... defaultUserMessageArgs) {
    super("error.msg.calendar." + postFix + ".not.the.same.as.meeting.frequency",
        defaultUserMessage);
  }
}
