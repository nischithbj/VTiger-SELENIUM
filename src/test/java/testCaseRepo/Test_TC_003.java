package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClasses.CreateNewContactPage;
import pomClasses.CreatingNewLeadPage;
import pomClasses.HomePage;
import pomClasses.Leadspage;

public class Test_TC_003 extends BaseClass{
	@Test(groups= {"Regression"})
	
	public void LE_003() throws EncryptedDocumentException, IOException {
		
		
		 HomePage hp = new HomePage(driver);
	     hp.clickOnLeadsMenu();
	     Leadspage lp= new Leadspage(driver);
	     lp.clickOnCreateNewLeadIcon();

	     String lname = eutil.getDataFromExcel ("Leads", 7, 1);
	     String company= eutil.getDataFromExcel ("Leads", 7, 2);
	     String mobile= eutil.getDataFromExcel ("Leads", 7, 3);
	     String Email = eutil.getDataFromExcel ("Leads", 7, 4);
	     String city = eutil.getDataFromExcel ("Leads", 7, 5);
	     String State = eutil.getDataFromExcel ("Leads", 7, 6);
	     String Country = eutil.getDataFromExcel ("Leads", 7, 7);
	     CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
	     cnlp.getCreateNewLeads(lname,company,mobile,Email,city,State,Country);
	}

}

