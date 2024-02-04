package com.lipalater.loan.util.pdf;

import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;

@FunctionalInterface
public interface PdfJob {

  void download(HttpServletResponse response, String fileName, Map<String, Object> params);
}