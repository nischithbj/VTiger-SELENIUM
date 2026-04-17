package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClasses.CreatingNewLeadPage;
import pomClasses.HomePage;
import pomClasses.Leadspage;


@Listeners(genericUtility.LintenersImplementation.class)
public class Test_TC_001 extends BaseClass {
	@Test(groups= {"Regression","System"},retryAnalyzer = genericUtility.RetryAnalyzerImplementation.class)

	public void LE_001() throws EncryptedDocumentException, IOException {

	HomePage hp = new HomePage(driver);

	hp.clickOnLeadsMenu();

	Leadspage lp = new Leadspage(driver);

	lp.clickOnCreateNewLeadIcon();

//	Assert.fail();
	String fname= eutil.getDataFromExcel("Leads", 1, 1);

	String Iname=eutil.getDataFromExcel ("Leads", 1, 2);

	String company= eutil.getDataFromExcel ("Leads", 1, 3);

	CreatingNewLeadPage cnlp =new CreatingNewLeadPage(driver);
	cnlp.getCreateNewLead(fname, Iname, company);
	}
	
}
