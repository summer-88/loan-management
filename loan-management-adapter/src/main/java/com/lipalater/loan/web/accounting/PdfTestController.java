package com.lipalater.loan.web.accounting;

import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.util.pdf.PdfUtil;
import org.openpdf.text.Document;
import org.openpdf.text.DocumentException;
import org.openpdf.text.Element;
import org.openpdf.text.Font;
import org.openpdf.text.FontFactory;
import org.openpdf.text.Image;
import org.openpdf.text.PageSize;
import org.openpdf.text.Paragraph;
import org.openpdf.text.Phrase;
import org.openpdf.text.Rectangle;
import org.openpdf.text.pdf.PdfName;
import org.openpdf.text.pdf.PdfPCell;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfString;
import org.openpdf.text.pdf.PdfWriter;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import java.awt.Color;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@Slf4j
@RequestMapping(value = "/pdftest")
public class PdfTestController {

  @GetMapping(value = "/export")
  @Operation(summary = "exportPdf")
  public void exportPdf(HttpServletResponse response) throws Exception {
    String fileName = "test.pdf";
    response.setContentType("application/pdf");// 设置输出格式头信息
    response.setCharacterEncoding("utf-8");
    fileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8).replace("\\+", "%20");
    response.setHeader("Content-disposition", "attachment;filename=" + fileName); //设置输出pdf的名字xxx
    response.setHeader("Access-Control-Expose-Headers", "Content-Disposition"); // 前端需要这个来读取Header

    try (Document document = new Document(PageSize.A3)) {
      document.setMargins(10, 10, 10, 10); // 设置页边距
      final PdfWriter instance = PdfWriter.getInstance(document, response.getOutputStream());

      document.open();

      Font font = new Font(Font.HELVETICA, 9, Font.NORMAL);//正常字体
      Font fontBold = new Font(Font.HELVETICA, 9, Font.BOLD);//加粗字体

      instance.getInfo().put(PdfName.CREATOR, new PdfString(Document.getVersion()));
      // step 4: we add a paragraph to the document

      PdfPTable titleTable = new PdfPTable(1);
      titleTable.setWidthPercentage(100);
      PdfPCell cell = new PdfPCell(new Phrase("Client Loan Schedule", FontFactory.getFont(
          FontFactory.HELVETICA, 13, Font.BOLD, Color.WHITE)));
      cell.setBackgroundColor(new Color(37, 141, 54));
      cell.setBorder(Rectangle.NO_BORDER);
      cell.setPaddingLeft(5);
      cell.setPaddingBottom(5);
      titleTable.addCell(cell);
      document.add(titleTable);

      document.add(new Paragraph("\n"));

      int columnNum = 4;
      PdfPTable infoTable = new PdfPTable(columnNum);
      infoTable.setWidthPercentage(100);
      float[] columnWidths = {20f, 30f, 20f, 30f}; // 百分比
      infoTable.setWidths(columnWidths);

      infoTable.addCell(PdfUtil.createNoBoardCell("Client:", fontBold));
      infoTable.addCell(PdfUtil.createNoBoardCell("George", font));
      infoTable.addCell(PdfUtil.createNoBoardCell("Long Term:", fontBold));
      infoTable.addCell(PdfUtil.createNoBoardCell("12 Months", font));
      PdfUtil.addEmptyCell(infoTable, columnNum);

      infoTable.addCell(PdfUtil.createNoBoardCell("Report date:", fontBold));
      infoTable.addCell(PdfUtil.createNoBoardCell("2024-02-02 18:23:56", font));
      infoTable.addCell(PdfUtil.createNoBoardCell("Amount:", fontBold));
      infoTable.addCell(PdfUtil.createNoBoardCell("20,000", font));
      PdfUtil.addEmptyCell(infoTable, columnNum);

      infoTable.addCell(PdfUtil.createNoBoardCell("Client ID:", fontBold));
      infoTable.addCell(PdfUtil.createNoBoardCell("0001-0000-27811", font));
      infoTable.addCell(PdfUtil.createNoBoardCell("Disbursement Charges:", fontBold));
      infoTable.addCell(PdfUtil.createNoBoardCell("500", font));
      PdfUtil.addEmptyCell(infoTable, columnNum);

      infoTable.addCell(PdfUtil.createNoBoardCell("Account ID:", fontBold));
      infoTable.addCell(PdfUtil.createNoBoardCell("000041667", font));
      infoTable.addCell(PdfUtil.createNoBoardCell("Net Loan Amount:", fontBold));
      infoTable.addCell(PdfUtil.createNoBoardCell("19,500", font));
      PdfUtil.addEmptyCell(infoTable, columnNum);

      infoTable.addCell(PdfUtil.createNoBoardCell("Date Approved:", fontBold));
      infoTable.addCell(PdfUtil.createNoBoardCell("2024-01-17", font));
      infoTable.addCell(PdfUtil.createNoBoardCell("Interest Rate:", fontBold));
      infoTable.addCell(PdfUtil.createNoBoardCell("10%", font));
      PdfUtil.addEmptyCell(infoTable, columnNum);

      document.add(infoTable);

      document.add(new Paragraph("\n"));

      PdfPTable scheduleTable = new PdfPTable(13);
      scheduleTable.setWidthPercentage(100);
      float[] scheduleWidth = {6f, 8f, 6f, 8f, 8f, 8f, 8f, 8f, 8f, 8f, 8f, 8f, 8f}; // 百分比
      scheduleTable.setWidths(scheduleWidth);

      PdfUtil.addEmptyCell(scheduleTable, 4);
      PdfUtil.addCell(scheduleTable, "Loan Amount and Balance", 3, fontBold);
      PdfUtil.addCell(scheduleTable, "Total Cost of Loan", 3, fontBold);
      PdfUtil.addEmptyCell(scheduleTable, 3);

      PdfUtil.addCell(scheduleTable, "#", 1, fontBold, Rectangle.TOP);
      PdfUtil.addCell(scheduleTable, "Date", 1, fontBold, Rectangle.TOP);
      PdfUtil.addCell(scheduleTable, "#Days", 1, fontBold, Rectangle.TOP);
      PdfUtil.addCell(scheduleTable, "Paid by", 1, fontBold, Rectangle.TOP | Rectangle.RIGHT);
      PdfUtil.addCell(scheduleTable, "Disbursement", 1, fontBold, Rectangle.TOP);
      PdfUtil.addCell(scheduleTable, "Principal Due", 1, fontBold, Rectangle.TOP);
      PdfUtil.addCell(scheduleTable, "Principal Balance", 1, fontBold,
          Rectangle.TOP | Rectangle.RIGHT);
      PdfUtil.addCell(scheduleTable, "Interest Due", 1, fontBold, Rectangle.TOP);
      PdfUtil.addCell(scheduleTable, "Fees", 1, fontBold, Rectangle.TOP);
      PdfUtil.addCell(scheduleTable, "Penalties", 1, fontBold, Rectangle.TOP | Rectangle.RIGHT);
      PdfUtil.addCell(scheduleTable, "Total Due", 1, fontBold, Rectangle.TOP);
      PdfUtil.addCell(scheduleTable, "Total Paid", 1, fontBold, Rectangle.TOP);
      PdfUtil.addCell(scheduleTable, "Total Outstanding", 1, fontBold, Rectangle.TOP);

      PdfUtil.addCell(scheduleTable, "0", 1, font, Rectangle.NO_BORDER, Element.ALIGN_CENTER);
      PdfUtil.addCell(scheduleTable, "2024-01-17", 1, font, Rectangle.NO_BORDER,
          Element.ALIGN_CENTER);
      PdfUtil.addCell(scheduleTable, "27", 1, font, Rectangle.NO_BORDER, Element.ALIGN_CENTER);
      PdfUtil.addCell(scheduleTable, "2024-02-13", 1, font, Rectangle.RIGHT, Element.ALIGN_CENTER);
      PdfUtil.addCell(scheduleTable, "20,000.00", 1, font, Rectangle.NO_BORDER,
          Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "10,000.00", 1, font, Rectangle.NO_BORDER,
          Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "5.00", 1, font, Rectangle.RIGHT, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "15,000.00", 1, font, Rectangle.NO_BORDER,
          Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "12,000.00", 1, font, Rectangle.NO_BORDER,
          Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "3.00", 1, font, Rectangle.RIGHT, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "23,000.00", 1, font, Rectangle.NO_BORDER,
          Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "44,000.00", 1, font, Rectangle.NO_BORDER,
          Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "22.00", 1, font, Rectangle.NO_BORDER, Element.ALIGN_RIGHT);

      PdfUtil.addCell(scheduleTable, "1", 1, font, Rectangle.NO_BORDER, Element.ALIGN_CENTER);
      PdfUtil.addCell(scheduleTable, "2024-03-17", 1, font, Rectangle.NO_BORDER,
          Element.ALIGN_CENTER);
      PdfUtil.addCell(scheduleTable, "15", 1, font, Rectangle.NO_BORDER, Element.ALIGN_CENTER);
      PdfUtil.addCell(scheduleTable, "2023-02-13", 1, font, Rectangle.RIGHT, Element.ALIGN_CENTER);
      PdfUtil.addCell(scheduleTable, "500.00", 1, font, Rectangle.NO_BORDER, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "100,000.00", 1, font, Rectangle.NO_BORDER,
          Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "25.00", 1, font, Rectangle.RIGHT, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "400.00", 1, font, Rectangle.NO_BORDER, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "300.00", 1, font, Rectangle.NO_BORDER, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "35235.00", 1, font, Rectangle.RIGHT, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "3300.00", 1, font, Rectangle.NO_BORDER, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "6600.00", 1, font, Rectangle.NO_BORDER, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "100", 1, font, Rectangle.NO_BORDER, Element.ALIGN_RIGHT);

      PdfUtil.addCell(scheduleTable, "Totals", 1, fontBold, Rectangle.TOP, Element.ALIGN_CENTER);
      PdfUtil.addCell(scheduleTable, " ", 1, font, Rectangle.TOP, Element.ALIGN_CENTER);
      PdfUtil.addCell(scheduleTable, "332", 1, font, Rectangle.TOP, Element.ALIGN_CENTER);
      PdfUtil.addCell(scheduleTable, " ", 1, font, Rectangle.TOP, Element.ALIGN_CENTER);
      PdfUtil.addCell(scheduleTable, "5000.00", 1, font, Rectangle.TOP, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "30,000.00", 1, font, Rectangle.TOP, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, " ", 1, font, Rectangle.TOP, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "3230.00", 1, font, Rectangle.TOP, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "5230.00", 1, font, Rectangle.TOP, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "235.00", 1, font, Rectangle.TOP, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "33020.00", 1, font, Rectangle.TOP, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "5.00", 1, font, Rectangle.TOP, Element.ALIGN_RIGHT);
      PdfUtil.addCell(scheduleTable, "23", 1, font, Rectangle.TOP, Element.ALIGN_RIGHT);

      document.add(scheduleTable);

      document.add(new Paragraph("\n"));

      Paragraph branchName = new Paragraph("Nairobi HQ", font);
      branchName.setAlignment(Element.ALIGN_CENTER);
      document.add(branchName);

      Paragraph address = new Paragraph(
          "Ngong Road, Ngong Lane, Daykio Plaza, 1st Floor, Office Suite 1.2", font);
      address.setAlignment(Element.ALIGN_CENTER);
      document.add(address);

      String logo = "https://lipalater.com/assets/images/logo.png";
      Image image = Image.getInstance(new URI(logo).toURL());
      image.setAlignment(Element.ALIGN_CENTER);
      image.scaleAbsolute(80, 20);
      document.add(image);
    } catch (DocumentException | IOException de) {
      log.error(de.getMessage());

      throw new BizException("exception");
    }
  }
}