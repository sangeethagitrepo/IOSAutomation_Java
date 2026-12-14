package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.util.*;

public class ExcelReader {

    /** Reads a sheet from the shared iOS_TestData workbook as a list of row maps. */
    public static List<Map<String, String>> getSheetAsMaps(String sheetName) {
        List<Map<String, String>> rows = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(TestDataPath.IOS_TEST_DATA);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName + " in " + TestDataPath.IOS_TEST_DATA);
            }
            Row header = sheet.getRow(0);
            if (header == null) {
                throw new IllegalArgumentException(
                        "Sheet has no header row: " + sheetName);
            }

            List<String> headers = new ArrayList<>();
            int colCount = header.getLastCellNum();
            for (int c = 0; c < colCount; c++) {
                Cell cell = header.getCell(c, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
                headers.add(cell == null ? "" : getCellValue(cell));
            }

            for (int r = 1; r <= sheet.getLastRowNum(); r++) {
                Row row = sheet.getRow(r);
                if (row == null) continue;

                Map<String, String> rowMap = new LinkedHashMap<>();
                boolean hasData = false;
                for (int c = 0; c < colCount; c++) {
                    Cell cell = row.getCell(c, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
                    String v = (cell == null) ? "" : getCellValue(cell);
                    rowMap.put(headers.get(c), v);
                    if (!v.isEmpty()) hasData = true;
                }
                if (hasData) rows.add(rowMap);
            }
        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to read Excel sheet: " + sheetName, e);
        }
        return rows;
    }

    /** Filter rows where columnName == value. */
    public static List<Map<String, String>> filterByColumn(
            List<Map<String, String>> rows, String columnName, String value) {
        List<Map<String, String>> out = new ArrayList<>();
        for (Map<String, String> row : rows) {
            if (value.equals(row.get(columnName))) out.add(row);
        }
        return out;
    }

    private static String getCellValue(Cell cell) {
        if (cell == null) return "";
        return new DataFormatter().formatCellValue(cell).trim();
    }
}