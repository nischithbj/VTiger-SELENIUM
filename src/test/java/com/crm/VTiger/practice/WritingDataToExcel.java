package com.crm.VTiger.practice;


import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import genericUtility.ExcelUtility;

public class WritingDataToExcel {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		/*FileInputStream fis = new FileInputStream("C:\\Users\\darsh\\Downloads\\Selinium.xls");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("cars");
		Row r = sh.getRow(2);
		Cell c = r.createCell(2);
		c.setCellValue("hyndai");
		FileOutputStream fos = new FileOutputStream("C:\\Users\\darsh\\Downloads\\Selinium.xls");
		wb.write(fos);*/
		ExcelUtility eutil = new ExcelUtility();
		eutil.writeDataToExcel("cars", 2, 4, "volvo");
		
	}


}
