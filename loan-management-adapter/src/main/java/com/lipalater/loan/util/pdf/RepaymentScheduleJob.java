package com.lipalater.loan.util.pdf;

import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class RepaymentScheduleJob implements PdfJob {

  @Override
  public void download(HttpServletResponse response, String fileName, Map<String, Object> params) {

  }

}