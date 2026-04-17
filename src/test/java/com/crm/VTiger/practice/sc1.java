package com.crm.VTiger.practice;

import java.awt.RenderingHints.Key;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.propertiesUtility;

public class sc1 {
	public static void main(String[] args) throws IOException, InterruptedException {
//		FileInputStream fis =new FileInputStream("C:\\Users\\NISCHITH\\Desktop\\New folder (2)\\practicepro.properties");
//		Properties prop = new Properties();
//		prop.load(fis);
		 propertiesUtility proputil= new  propertiesUtility();
		String url = proputil.getDataFromproperties("url");
		String un = proputil.getDataFromproperties("Username");
		String pass = proputil.getDataFromproperties("Password"); 
		WebDriver driver=new ChromeDriver();
		driver.get(url);
		Thread.sleep(2000);
		driver.findElement(By.name("username")).sendKeys(un,Keys.TAB,pass,Keys.ENTER);;
		
	}

}
