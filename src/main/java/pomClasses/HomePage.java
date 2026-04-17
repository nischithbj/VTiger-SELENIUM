package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.seleniumUtility;

public class HomePage {

	@FindBy(xpath = "(//a[text()='Leads'])[1]")
	private WebElement leadsMenu;
	
	@FindBy(xpath = "//a[text()='Contacts']")
	private WebElement contactsMenu;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountsIcon;
	
	@FindBy(xpath = "//a[text()='Sign Out']")
	private WebElement  signoutOption;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getleadsMenu() {
		return leadsMenu;
	}
	
	public WebElement getcontactsMenu() {
		return contactsMenu;
	}
	
	public WebElement getaccountIcon() {
		return accountsIcon;
	}
	
	public WebElement signoutOption() {
		return signoutOption;
	}
	
	public void clickOnLeadsMenu() {
		getleadsMenu().click();
	}
	
	public void clickOnContactsMenu() {
		getcontactsMenu().click();
	}

	public void signOutOption(WebDriver driver) {
		seleniumUtility sutil = new seleniumUtility();
		sutil.mouseHovering(driver, getaccountIcon());
		signoutOption().click();
	}
}

		