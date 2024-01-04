package com.lipalater.loan.domain.calendar.service;

import com.lipalater.loan.domain.calendar.domain.CalendarEntityType;
import com.lipalater.loan.domain.calendar.domain.CalendarFrequencyType;
import com.lipalater.loan.domain.calendar.domain.CalendarRemindBy;
import com.lipalater.loan.domain.calendar.domain.CalendarType;
import com.lipalater.loan.domain.calendar.domain.CalendarWeekDaysType;
import com.lipalater.loan.domain.common.model.EnumOptionData;
import com.lipalater.loan.dto.loan.enums.NthDayType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public final class CalendarEnumerations {

  private CalendarEnumerations() {

  }

  public static EnumOptionData calendarEntityType(final int id) {
    return calendarEntityType(CalendarEntityType.fromInt(id));
  }

  public static EnumOptionData calendarEntityType(final CalendarEntityType entityType) {
    final EnumOptionData optionData = new EnumOptionData(entityType.getValue().longValue(),
        entityType.getCode(),
        entityType.toString());
    return optionData;
  }

  public static List<EnumOptionData> calendarEntityType(final CalendarEntityType[] entityTypes) {
    final List<EnumOptionData> optionData = new ArrayList<>();
    for (final CalendarEntityType entityType : entityTypes) {
      optionData.add(calendarEntityType(entityType));
    }
    return optionData;
  }

  public static EnumOptionData calendarType(final int id) {
    return calendarType(CalendarType.fromInt(id));
  }

  public static EnumOptionData calendarType(final CalendarType type) {
    final EnumOptionData optionData = new EnumOptionData(type.getValue().longValue(),
        type.getCode(), type.toString());
    return optionData;
  }

  public static List<EnumOptionData> calendarType(final CalendarType[] types) {
    final List<EnumOptionData> optionData = new ArrayList<>();
    for (final CalendarType type : types) {
      optionData.add(calendarType(type));
    }
    return optionData;
  }

  public static EnumOptionData calendarRemindBy(final int id) {
    return calendarRemindBy(CalendarRemindBy.fromInt(id));
  }

  public static EnumOptionData calendarRemindBy(final CalendarRemindBy remindBy) {
    final EnumOptionData optionData = new EnumOptionData(remindBy.getValue().longValue(),
        remindBy.getCode(), remindBy.toString());
    return optionData;
  }

  public static List<EnumOptionData> calendarRemindBy(final CalendarRemindBy[] remindBys) {
    final List<EnumOptionData> optionData = new ArrayList<>();
    for (final CalendarRemindBy remindBy : remindBys) {
      optionData.add(calendarRemindBy(remindBy));
    }
    return optionData;
  }

  public static EnumOptionData calendarFrequencyType(final int id) {
    return calendarFrequencyType(CalendarFrequencyType.fromInt(id));
  }

  public static EnumOptionData calendarFrequencyType(
      final CalendarFrequencyType calendarFrequencyType) {
    EnumOptionData optionData = null;
    if (!calendarFrequencyType.isInvalid()) {
      optionData = new EnumOptionData(calendarFrequencyType.getValue().longValue(),
          calendarFrequencyType.getCode(),
          calendarFrequencyType.toString());
    }
    return optionData;
  }

  public static List<EnumOptionData> calendarFrequencyType(
      final CalendarFrequencyType[] calendarFrequencyTypes) {
    final List<EnumOptionData> optionData = new ArrayList<>();
    for (final CalendarFrequencyType calendarFrequencyType : calendarFrequencyTypes) {
      if (!calendarFrequencyType.isInvalid()) {
        optionData.add(calendarFrequencyType(calendarFrequencyType));
      }
    }
    return optionData;
  }

  public static EnumOptionData calendarWeekDaysType(final int id) {
    return calendarWeekDaysType(CalendarWeekDaysType.fromInt(id));
  }

  public static EnumOptionData calendarWeekDaysType(
      final CalendarWeekDaysType calendarWeekDaysType) {
    EnumOptionData optionData = null;
    if (!calendarWeekDaysType.isInvalid()) {
      optionData = new EnumOptionData(calendarWeekDaysType.getValue().longValue(),
          calendarWeekDaysType.getCode(),
          calendarWeekDaysType.toString());
    }
    return optionData;
  }

  public static List<EnumOptionData> calendarWeekDaysType(
      final CalendarWeekDaysType[] calendarWeekDaysTypes) {
    final List<EnumOptionData> optionData = new ArrayList<>();
    for (final CalendarWeekDaysType calendarWeekDaysType : calendarWeekDaysTypes) {
      if (!calendarWeekDaysType.isInvalid()) {
        optionData.add(calendarWeekDaysType(calendarWeekDaysType));
      }
    }
    return optionData;
  }

  public static EnumOptionData calendarFrequencyNthDayType(final int id) {
    return calendarFrequencyNthDayType(NthDayType.fromInt(id));
  }

  public static EnumOptionData calendarFrequencyNthDayType(
      final NthDayType calendarFrequencyNthDayType) {
    final EnumOptionData optionData = new EnumOptionData(
        calendarFrequencyNthDayType.getValue().longValue(),
        calendarFrequencyNthDayType.getCode(), calendarFrequencyNthDayType.toString());
    return optionData;
  }

  public static List<EnumOptionData> calendarFrequencyNthDayType() {
    final List<EnumOptionData> optionData = Arrays.asList(
        calendarFrequencyNthDayType(NthDayType.ONE),
        calendarFrequencyNthDayType(NthDayType.TWO), calendarFrequencyNthDayType(NthDayType.THREE),
        calendarFrequencyNthDayType(NthDayType.FOUR), calendarFrequencyNthDayType(NthDayType.LAST),
        calendarFrequencyNthDayType(NthDayType.ONDAY));
    return optionData;
  }
}
