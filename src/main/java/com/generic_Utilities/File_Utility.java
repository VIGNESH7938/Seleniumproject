package com.generic_Utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class File_Utility {

	public static String getPropertiesData(String key)
	{
		FileInputStream fis=null;
		
		try {
		fis=new FileInputStream("./src/main/resources/commonData.properties");
		} catch(FileNotFoundException e) {
			e.printStackTrace();
		}
		
		Properties prop=new Properties();
		try {
			prop.load(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String data = prop.getProperty(key);
		return data;
	}
	
	public static String getSingleStringDataFromExcel(String sheetname,int rowindex,int column) 
	{
		
		FileInputStream fis=null;
		try {
			fis=new FileInputStream("./src/test/resources/TestScriptData.xlsx");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Workbook workbook=null;
		try {
			workbook= WorkbookFactory.create(fis);
		} catch (EncryptedDocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Sheet sheet = workbook.getSheet(sheetname);
		Row row = sheet.getRow(rowindex);
		Cell cell = row.getCell(column);
		String data = cell.getStringCellValue();
		return data;
	}
	
	
	public static String getSingleIntDataFromExcel(String sheetName,int rowIndex,int columnIndex)
	{
		FileInputStream fis=null;
		Workbook workbook=null;
		try {
			fis=new FileInputStream("./src/test/resources/TestScriptData.xlsx");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			workbook= WorkbookFactory.create(fis);
		} catch (EncryptedDocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Sheet sheet = workbook.getSheet(sheetName);
		Row row = sheet.getRow(rowIndex);
		Cell cell = row.getCell(columnIndex);
		long numericCellValue =(long) cell.getNumericCellValue();
		String value = String.valueOf(numericCellValue);
		return value;
	}
	
}
