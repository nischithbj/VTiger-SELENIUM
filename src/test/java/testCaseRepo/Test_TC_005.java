package testCaseRepo;
	import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClasses.ContactsPage;
import pomClasses.CreateNewContactPage;
import pomClasses.HomePage;

	public class Test_TC_005 extends BaseClass{

		@Test(groups= {"Smoke"})


		public void CON_001() throws EncryptedDocumentException, IOException {

		      HomePage hp = new HomePage(driver);
		      hp.clickOnContactsMenu();
		      ContactsPage con= new ContactsPage(driver);
		      con.clickOnCreateContactsMenu();
		      //String fname = eutil.getDataFromExcel("Contacts", 4, 1);
		      String lname = eutil.getDataFromExcel ("Contacts", 4, 1);
		      String Department = eutil.getDataFromExcel ("Contacts", 4, 2);
		      String email = eutil.getDataFromExcel ("Contacts", 4, 3);
		      String mobile = eutil.getDataFromExcel ("Contacts", 4, 4);
		      CreateNewContactPage cnlp = new CreateNewContactPage(driver);
		      cnlp.getCreateNewContacts(lname,Department,email,mobile);
		}
	}
