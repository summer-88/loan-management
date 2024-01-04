package com.lipalater.loan.domain.util;

import com.lipalater.loan.domain.exception.BizException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoUnit;


public final class DateUtils {

  public static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";
  public static final String DEFAULT_DATETIME_FORMAT = DEFAULT_DATE_FORMAT + " HH:mm:ss";
  public static final DateTimeFormatter DEFAULT_DATETIME_FORMATTER = new DateTimeFormatterBuilder().appendPattern(
          DEFAULT_DATETIME_FORMAT)
      .toFormatter();
  public static final DateTimeFormatter DEFAULT_DATE_FORMATTER = new DateTimeFormatterBuilder().appendPattern(
          DEFAULT_DATE_FORMAT)
      .toFormatter();

  private DateUtils() {

  }

  public static ZoneId getSystemZoneId() {
    return ZoneId.systemDefault();
  }

  public static ZoneId getDateTimeZoneOfTenant() {
    return ZoneId.systemDefault();
  }

  public static LocalDate getLocalDateOfTenant() {
    final ZoneId zone = getDateTimeZoneOfTenant();
    return LocalDate.now(zone);
  }

  public static LocalDateTime getLocalDateTimeOfTenant() {
    final ZoneId zone = getDateTimeZoneOfTenant();
    return LocalDateTime.now(zone).truncatedTo(ChronoUnit.SECONDS);
  }

  public static OffsetDateTime getOffsetDateTimeOfTenant() {
    final ZoneId zone = getDateTimeZoneOfTenant();
    return OffsetDateTime.now(zone).truncatedTo(ChronoUnit.SECONDS);
  }

  public static LocalDateTime getLocalDateTimeOfSystem() {
    return LocalDateTime.now(ZoneId.systemDefault()).truncatedTo(ChronoUnit.SECONDS);
  }

  public static LocalDate parseLocalDate(final String stringDate, final String pattern,
      final ZoneId zoneId) {
    try {
      DateTimeFormatter dateStringFormat;
      if (zoneId != null) {
        dateStringFormat = DateTimeFormatter.ofPattern(pattern).withZone(zoneId);
      } else {
        dateStringFormat = DateTimeFormatter.ofPattern(pattern);
      }
      final ZonedDateTime dateTime = ZonedDateTime.parse(stringDate, dateStringFormat);
      return dateTime.toLocalDate();
    } catch (final IllegalArgumentException e) {
      throw new BizException("validation.msg.validation.errors.exist", "Validation errors exist.",
          e);
    }
  }

  public static LocalDate parseLocalDate(final String stringDate, final String pattern) {
    return parseLocalDate(stringDate, pattern, getDateTimeZoneOfTenant());
  }

  public static boolean isDateInTheFuture(final LocalDate localDate) {
    return localDate.isAfter(getLocalDateOfTenant());
  }

  public static LocalDate getBusinessLocalDate() {
    return LocalDate.now();
  }

}
