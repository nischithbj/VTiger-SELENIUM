package com.crm.VTiger.practice;

import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.ExcelUtility;
import genericUtility.propertiesUtility;
import genericUtility.seleniumUtility;
import pomClasses.CreatingNewLeadPage;
import pomClasses.HomePage;
import pomClasses.Leadspage;
import pomClasses.LoginPage;

public class POMPractice {
	@FindBy(name = "user_name")
	WebElement usernameTF;
	
	public POMPractice(WebDriver driver) {
		
		PageFactory.initElements(driver, this);

	}

	public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		propertiesUtility pU = new propertiesUtility();
		
		String dataFromProertiesURL = pU.getDataFromproperties("url");

		seleniumUtility sU = new seleniumUtility();
		
		sU.accessApplication(driver, dataFromProertiesURL);
		
		sU.maximizeWindow(driver);
		
		sU.implicityWait(driver, 15);
		
		
		String dataFromProertiesUn = pU.getDataFromproperties("username");
		
		String dataFromProertiesPWD = pU.getDataFromproperties("password");
		
//		driver.findElement(By.name("user_name")).sendKeys(dataFromProertiesUn,Keys.TAB, dataFromProertiesPWD , Keys.ENTER);
		
//		WebElement usernameTF = driver.findElement(By.name("user_name"));
		
//		POMPractice pomPractice = new POMPractice(driver);
//		
//		pomPractice.usernameTF.sendKeys(dataFromProertiesUn);
//		
//		Thread.sleep(2000);
//		sU.refreshWebPage(driver);
//		Thread.sleep(2000);
//		
//		pomPractice.usernameTF.sendKeys(dataFromProertiesUn);
		
		LoginPage loginPage = new LoginPage(driver);
		loginPage.LoginApplication(dataFromProertiesUn, dataFromProertiesPWD);
		HomePage homePage = new HomePage(driver);
		
		homePage.clickOnLeadsMenu();
		
		Leadspage leadspage = new Leadspage(driver);
		leadspage.clickOnCreateNewLeadIcon();
		
		ExcelUtility eutil = new ExcelUtility();
		
		String fname = eutil.getDataFromExcel("leads",1,1);
		String lname = eutil.getDataFromExcel("leads",1,2);
		String company = eutil.getDataFromExcel("leads",1,3);
		
		CreatingNewLeadPage creatingNewLeadPage = new CreatingNewLeadPage(driver);
		creatingNewLeadPage.getCreateNewLead(fname,lname,company);
		
		
		
		
		homePage.signOutOption(driver);
		
		
	}

	
}

