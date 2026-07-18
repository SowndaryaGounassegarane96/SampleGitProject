package com.sample;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class ExcelUtilityClass {
	
	
	

	    @DataProvider(name = "login")
	    public static Object[][] getExcelData() throws IOException {

	        FileInputStream fis = new FileInputStream("src/test/resources/login.xlsx");

	        Workbook workbook = WorkbookFactory.create(fis);

	        Sheet sheet = workbook.getSheetAt(0);

	        int rows = sheet.getPhysicalNumberOfRows();
	        int cols = sheet.getRow(0).getPhysicalNumberOfCells();

	        Object[][] data = new Object[rows - 1][cols];

	        for (int i = 1; i < rows; i++) {

	            for (int j = 0; j < cols; j++) {

	                data[i - 1][j] = sheet.getRow(i).getCell(j).toString();

	            }

	        }

	        workbook.close();
	        fis.close();

	        return data;
	    }
	}


