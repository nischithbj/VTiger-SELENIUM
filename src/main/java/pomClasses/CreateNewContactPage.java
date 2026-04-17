package pomClasses;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.seleniumUtility;

public class CreateNewContactPage {
	
	@FindBy(name="firstname")
	private WebElement firstNameTextField;
	
	@FindBy(name="lastname")
	private WebElement lastNameTextField;
	
	@FindBy(name="title")
	private WebElement titleTextField;
	
	@FindBy(name="department")
	private WebElement departmentTextField;
	
	@FindBy(name="email")
	private WebElement emailTextField;
	
	@FindBy(name="mobile")
	private WebElement mobileTextField;
	
	@FindBy(name="mailingcity")
	private WebElement mailingCityTextField;
	
	@FindBy(name="mailingstate")
	private WebElement mailingStateTextField;
	
	@FindBy(name="mailingcountry")
	private WebElement mailingCountryTextField;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	public CreateNewContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
	
	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getTitleTextField() {
		return titleTextField;
	}

	public WebElement getdepartmentTextField() {
		return departmentTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getMobileTextField() {
		return mobileTextField;
	}

	public WebElement getMailingCityTextField() {
		return mailingCityTextField;
	}

	public WebElement getMailingStateTextField() {
		return mailingStateTextField;
	}

	public WebElement getMailingCountryTextField() {
		return mailingCountryTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public seleniumUtility getSutil() {
		return sutil;
	}



	/**
	 * this is a bisness library to create a new contact
	 * @param fName
	 * @param lName
	 * @param title
	 */
    seleniumUtility sutil =new seleniumUtility();
	public void getCreateNewContacts(String fname, String lname, String title) {
		// TODO Auto-generated method stub
		getFirstNameTextField().sendKeys(fname);
		getLastNameTextField().sendKeys(lname);
		getTitleTextField().sendKeys(title);
		getSaveButton().click();
		
	}
	
	public void getCreateNewContacts(String lName,String department,String email, String mobile) {
		getLastNameTextField().sendKeys(lName);
		getdepartmentTextField().sendKeys(department);
		getEmailTextField().sendKeys(email);
		
		getMobileTextField().sendKeys(mobile);
		
		getSaveButton().click();
		
	}
	
	
	public void getCreateNewContacts(String lName,String title,String email, String Mailingcity, String Mailingstate , String Mailingcountry) {
		getLastNameTextField().sendKeys(lName);
		getTitleTextField().sendKeys(title);
		getEmailTextField().sendKeys(email);
		getMailingCityTextField().sendKeys(Mailingcity);
		getMailingStateTextField().sendKeys(Mailingstate);
		getMailingCountryTextField().sendKeys(Mailingcountry);

		getSaveButton().click();
		
	}
	

	
}