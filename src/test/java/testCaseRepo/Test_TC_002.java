package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClasses.CreatingNewLeadPage;
import pomClasses.HomePage;
import pomClasses.Leadspage;

public class Test_TC_002 extends BaseClass {
	@Test(groups= {"Smokeb"})
	public void LE_002() throws EncryptedDocumentException, IOException {

	HomePage hp =new HomePage(driver);

	hp.clickOnLeadsMenu();
	Leadspage lp =new Leadspage(driver);

	lp.clickOnCreateNewLeadIcon();

	String Iname=eutil.getDataFromExcel("Leads", 4, 1);

	String company= eutil.getDataFromExcel("Leads", 4, 2);
	String title= eutil.getDataFromExcel("Leads", 4, 3);
	String leadSource= eutil.getDataFromExcel ("Leads", 4, 4);
	String noOfEmp= eutil.getDataFromExcel ("Leads", 4, 5);
	CreatingNewLeadPage cnlp =new CreatingNewLeadPage(driver);
	cnlp.getCreateNewLeads(Iname, company, title, leadSource, noOfEmp);

}
//	@Test
//	public void m1() {
//		System.out.println("his");
	}

