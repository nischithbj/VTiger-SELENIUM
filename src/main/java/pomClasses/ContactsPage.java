package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {
	/**
	 * This is for create new Contact from Web Page
	 */
		
		
	@FindBy(xpath = "//img[@title=\"Create Contact...\"]")
	private WebElement createNewContacts;
	
	
	public ContactsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	public WebElement getCreateNewContacts() {
		return createNewContacts;
	}
	
	
	public void contactsPage(){
		getCreateNewContacts().click();
	}


	public void clickOnCreateContactsMenu() {
		getCreateNewContacts().click();
	}
}
