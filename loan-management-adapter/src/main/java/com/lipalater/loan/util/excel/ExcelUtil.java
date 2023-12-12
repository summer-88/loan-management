package com.lipalater.loan.util.excel;


import com.alibaba.excel.EasyExcelFactory;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.Serializable;
import java.net.URLEncoder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ExcelUtil {

  private ExcelUtil() {

  }

  public static <T extends Serializable, P extends PageQuery> void exportExcel(
      HttpServletResponse response,
      String fileName,
      Class<T> resultClass, P params, ReportJob<T, P> reportJob) {
    Assert.isTrue(!fileName.contains("."), "Filename should not contains suffix name");
    fileName = fileName + ".xlsx";

    ServletOutputStream outputStream;
    try {
      response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
      response.setCharacterEncoding("utf-8");
      fileName = URLEncoder.encode(fileName, "UTF-8").replace("\\+", "%20"); // 如果fileName为中文，必须编码
      response.setHeader("Content-disposition", "attachment;filename=" + fileName);
      response.setHeader("Access-Control-Expose-Headers", "Content-Disposition"); // 前端需要这个来读取Header
      outputStream = response.getOutputStream();
    } catch (IOException e) {
      log.error("io exception", e);

      throw new BizException("io exception");
    }

    int pageNo = 1;
    int pageSize = 1000;
    int maxSingleSheetNum = 1000000; // maxSingleSheetNum应该为pageSize的整数倍，这样避免处理单个sheet可能没满或者超出maxSingleSheetNum的数量
    params.setPageIndex(pageNo);
    params.setPageSize(pageSize);
    PageResponse<T> page = reportJob.getPage(params);
    String sheetName = "Sheet";

    log.info("start to export excel:" + fileName);
    try (ExcelWriter excelWriter = EasyExcelFactory.write(outputStream, resultClass)
        .build()) {
      if (maxSingleSheetNum >= page.getTotalCount()) { // 单sheet
        writeSingSheet(page, sheetName, excelWriter, params, reportJob);
      } else { // 多sheet
        writeMultipleSheet(page, maxSingleSheetNum, sheetName, excelWriter, params, reportJob);
      }
    }
    log.info("end to export excel:" + fileName);
  }

  private static <T extends Serializable, P extends PageQuery> void writeSingSheet(
      PageResponse<T> page, String sheetName, ExcelWriter excelWriter, P params,
      ReportJob<T, P> reportJob) {
    int pageNo = page.getPageIndex();
    int pageSize = page.getPageSize();
    int totalCount = page.getTotalCount();
    int currCount = pageSize >= totalCount ? totalCount : pageSize;

    WriteSheet writeSheet = EasyExcelFactory.writerSheet(sheetName).build();
    while (pageNo <= page.getTotalPages()) {
      log.info("currCount is: " + currCount);
      excelWriter.write(reportJob.getPage(params).getData(), writeSheet);
      params.setPageIndex(++pageNo);
      currCount = (currCount + pageSize >= totalCount ? totalCount
          : currCount + pageSize);
    }
  }

  private static <T extends Serializable, P extends PageQuery> void writeMultipleSheet(
      PageResponse<T> page, Integer maxSingleSheetNum, String sheetName, ExcelWriter excelWriter,
      P params, ReportJob<T, P> reportJob) {
    int pageNo = page.getPageIndex();
    int pageSize = page.getPageSize();
    int totalCount = page.getTotalCount();
    int currCount = pageSize >= totalCount ? totalCount : pageSize;

    int sheetNum = totalCount % maxSingleSheetNum == 0 ? totalCount / maxSingleSheetNum
        : totalCount / maxSingleSheetNum + 1;
    log.info("sheetNum is:" + sheetNum);
    for (int i = 1; i <= sheetNum; i++) {
      int currSheetNum = 0;
      log.info("start to export excel sheet:" + i);
      WriteSheet writeSheet = EasyExcelFactory.writerSheet(i, sheetName + "-" + i).build();
      while (pageNo <= page.getTotalPages()) {
        log.info("currCount is: " + currCount);
        excelWriter.write(reportJob.getPage(params).getData(), writeSheet);
        params.setPageIndex(++pageNo);
        currCount = (currCount + pageSize >= totalCount ? totalCount
            : currCount + pageSize);
        currSheetNum += pageSize;
        if (currSheetNum >= maxSingleSheetNum) {
          break;
        }
      }
      log.info("end to export excel sheet:" + i);
    }
  }
}
