package com.parameter;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
	
	 public static String getData(String key) {

	        String value = null;

	        try {
	            FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//test//resources//ExcelData//Data.xlsx");
	            Workbook workbook = new XSSFWorkbook(fis);
	            Sheet sheet = workbook.getSheetAt(0);

	            DataFormatter formatter = new DataFormatter();

	            int rowCount = sheet.getLastRowNum();

	            for (int i = 0; i <= rowCount; i++) {

	                Row row = sheet.getRow(i);

	                String keyCell = formatter.formatCellValue(row.getCell(0));

	                if (keyCell.equalsIgnoreCase(key)) {

	                    value = formatter.formatCellValue(row.getCell(1));
	                    break;
	                }
	            }

	            workbook.close();
	            fis.close();

	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        return value;
	    }

}
