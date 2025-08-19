package com.pandemic.cucumber.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.*;

public class ExcelReader {

    private Sheet sheet;

    public ExcelReader(String filePath, String sheetName) {
        try {
            FileInputStream fis = new FileInputStream(filePath);
            Workbook workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Map<String, String>> readSheetData() {
        List<Map<String, String>> data = new ArrayList<>();
        Row headerRow = sheet.getRow(0);
        int numCols = headerRow.getLastCellNum();

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            Map<String, String> rowMap = new HashMap<>();

            for (int j = 0; j < numCols; j++) {
                Cell headerCell = headerRow.getCell(j);
                Cell cell = row.getCell(j);

                String key = headerCell.getStringCellValue();
                String value = cell != null ? cell.toString() : "";
                rowMap.put(key, value);
            }

            data.add(rowMap);
        }

        return data;
    }
}
