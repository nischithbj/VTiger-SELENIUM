package testCaseRepo;

	import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClasses.CreateNewContactPage;
import pomClasses.HomePage;
import pomClasses.ContactsPage;
	public class Test_TC_004 extends BaseClass{

		@Test(groups= {"Smoke","System"})


		public void CON_001() throws EncryptedDocumentException, IOException {

		      HomePage hp = new HomePage(driver);
		      hp.clickOnContactsMenu();
		      ContactsPage con= new ContactsPage(driver);
		      con.clickOnCreateContactsMenu();
		      String fname = eutil.getDataFromExcel("Contacts", 1, 1);
		      String department = eutil.getDataFromExcel ("Contacts", 1, 2);
		      String email = eutil.getDataFromExcel ("Contacts", 1, 3);
		      String mobile = eutil.getDataFromExcel ("Contacts", 1, 3);
		      CreateNewContactPage cnlp = new CreateNewContactPage(driver);
		      cnlp.getCreateNewContacts(fname, department, email);
		
		}
		}
	
