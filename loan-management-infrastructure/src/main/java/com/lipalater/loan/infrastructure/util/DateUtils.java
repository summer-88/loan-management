package com.lipalater.loan.infrastructure.util;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import java.time.LocalDate;
import java.util.Date;

public class DateUtils {

  public static Date transferLocalDateToDate(LocalDate localDate) {
    if (localDate == null) {
      return null;
    } else {
      return DateUtil.parseDate(LocalDateTimeUtil.formatNormal(localDate));
    }
  }
}
