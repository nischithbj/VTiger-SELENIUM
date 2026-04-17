package com.crm.VTiger.practice;

import java.io.IOException;

import genericUtility.propertiesUtility;


public class sc2 {
	public static void main(String[] args) throws IOException {
//		FileInputStream fis =new FileInputStream("C:\\Users\\NISCHITH\\Desktop\\New folder (2)\\practicepro.properties");
//		Properties prop = new Properties();
//		prop.load(fis);
//		prop.setProperty("mobile", "987654321");
//		FileOutputStream fos = new FileOutputStream("C:\\Users\\NISCHITH\\Desktop\\New folder (2)\\practicepro.properties");
//		prop.store(fos, "mobile number updated");
		
		
		propertiesUtility prou = new propertiesUtility();
		prou.writeDataToProperties("username", "nischi", "username is updateded");
		
	}
      	
}
