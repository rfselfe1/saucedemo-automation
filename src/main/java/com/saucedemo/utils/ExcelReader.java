package com.saucedemo.utils;

import java.io.IOException;
import java.io.InputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public final class ExcelReader {

    private ExcelReader() {
        // Prevent object creation
    }

    public static String getCellValue(
            String fileName,
            String sheetName,
            int rowIndex,
            int columnIndex
    ) {

        String resourcePath = "testdata/" + fileName;

        try (InputStream input =
                     ExcelReader.class
                             .getClassLoader()
                             .getResourceAsStream(resourcePath)) {

            if (input == null) {
                throw new IllegalStateException(
                        "Excel file not found: " + resourcePath
                );
            }

            try (Workbook workbook =
                         WorkbookFactory.create(input)) {

                Sheet sheet = workbook.getSheet(sheetName);

                if (sheet == null) {
                    throw new IllegalArgumentException(
                            "Sheet not found: " + sheetName
                    );
                }

                Row row = sheet.getRow(rowIndex);

                if (row == null) {
                    throw new IllegalArgumentException(
                            "Row not found: " + rowIndex
                    );
                }

                return row
                        .getCell(columnIndex)
                        .toString();
            }

        } catch (IOException e) {
            throw new RuntimeException(
                    "Unable to read Excel test data",
                    e
            );
        }
    }
}