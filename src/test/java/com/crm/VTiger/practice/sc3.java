package com.crm.VTiger.practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class sc3 {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis= new FileInputStream("‪C:\\Users\\NISCHITH\\Desktop\\New folder (2)\\New XLSX Worksheet.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		Row r=sh.getRow(2);
		Cell  c=r.getCell(3);
		String value=c.getStringCellValue();
		System.out.println(value);
		Cell c2 =wb.getSheet("cartoon").getRow(2).getCell(1);
		String value2=c2.getStringCellValue();
		System.out.println(value2);
		
		
		
		
		
		
	}

}
