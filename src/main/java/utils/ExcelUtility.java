package utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.*;

public class ExcelUtility {

    private XSSFWorkbook workbook;
    private XSSFSheet sheet;
    private final String filePath;

    // Constructor
    public ExcelUtility(String filePath, String sheetName) {
        this.filePath = filePath;

        try {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
            fis.close();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    //READ
    public String getCellData(int row, int col) {
        try {
            return sheet.getRow(row).getCell(col).toString().trim();
        } catch (Exception e) {
            return "";
        }
    }

    //WRITE (No saving here)
    public void setCellData(int rowNum, int colNum, String value) {
        try {
            XSSFRow row = sheet.getRow(rowNum);
            if (row == null) {
                row = sheet.createRow(rowNum);
            }

            XSSFCell cell = row.getCell(colNum);
            if (cell == null) {
                cell = row.createCell(colNum);
            }

            cell.setCellValue(value);

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    // SAVE METHOD 
    public void save() {
        try {
            FileOutputStream fos = new FileOutputStream(filePath);
            workbook.write(fos);
            fos.close();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    //Close workbook
    public void close() {
        try {
            workbook.close();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}