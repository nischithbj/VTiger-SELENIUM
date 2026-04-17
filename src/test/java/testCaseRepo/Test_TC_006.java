package testCaseRepo;

	import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClasses.ContactsPage;
import pomClasses.CreateNewContactPage;
import pomClasses.CreatingNewLeadPage;
import pomClasses.HomePage;

	public class Test_TC_006 extends BaseClass{

		
		@Test(groups= {"System"})


		public void CON_003() throws EncryptedDocumentException, IOException {

		      HomePage hp = new HomePage(driver);
		      hp.clickOnContactsMenu();
		      ContactsPage con= new ContactsPage(driver);
		      con.clickOnCreateContactsMenu();
		      //String fname = eutil.getDataFromExcel("Contacts", 4, 1);
		      String lname = eutil.getDataFromExcel ("Contacts", 7, 1);
		      String title = eutil.getDataFromExcel ("Contacts", 7, 2);
		      String email = eutil.getDataFromExcel ("Contacts", 7, 3);
		      String milingcity = eutil.getDataFromExcel ("Contacts", 7, 4);
		      String milingstate = eutil.getDataFromExcel ("Contacts", 7, 5);
		      String milingcountry = eutil.getDataFromExcel ("Contacts", 7, 6);
		      CreateNewContactPage cnlp = new CreateNewContactPage(driver);
		      cnlp.getCreateNewContacts(lname,title,email,milingcity,milingstate,milingcountry);
		}
	}
