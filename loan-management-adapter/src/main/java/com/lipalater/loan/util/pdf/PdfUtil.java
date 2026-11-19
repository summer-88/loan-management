package com.lipalater.loan.util.pdf;

import org.openpdf.text.Element;
import org.openpdf.text.Font;
import org.openpdf.text.Paragraph;
import org.openpdf.text.Phrase;
import org.openpdf.text.Rectangle;
import org.openpdf.text.pdf.PdfPCell;
import org.openpdf.text.pdf.PdfPTable;

public class PdfUtil {

  private PdfUtil() {
  }

  public static PdfPCell createNoBoardCell(String text, Font font) {
    PdfPCell cell = font == null ? new PdfPCell(new Paragraph(text)) : new PdfPCell(new Paragraph(text, font));
    cell.setBorder(Rectangle.NO_BORDER); // 设置单元格无边框
    return cell;
  }

  public static void addEmptyCell(PdfPTable table, int colSpan) {
    PdfPCell cell = new PdfPCell(new Paragraph(" "));
    cell.setColspan(colSpan);
    cell.setBorder(Rectangle.NO_BORDER);
    cell.setFixedHeight(5);
    table.addCell(cell);
  }

  public static void addCell(PdfPTable table, String text, int colSpan, Font font) {
    PdfPCell cell = new PdfPCell(new Phrase(text, font));
    cell.setColspan(colSpan);
    cell.setHorizontalAlignment(Element.ALIGN_CENTER); // 设置文本居中对齐
    table.addCell(cell);
  }

  public static void addCell(PdfPTable table, String text, int colSpan, Font font, int border) {
    PdfPCell cell = new PdfPCell(new Phrase(text, font));
    cell.setColspan(colSpan);
    cell.setHorizontalAlignment(Element.ALIGN_CENTER); // 设置文本居中对齐
    cell.setBorder(border);
    table.addCell(cell);
  }

  public static void addCell(PdfPTable table, String text, int colSpan, Font font, int border, int align) {
    PdfPCell cell = new PdfPCell(new Phrase(text, font));
    cell.setColspan(colSpan);
    cell.setHorizontalAlignment(align); // 设置文本居中对齐
    cell.setBorder(border);
    table.addCell(cell);
  }
}