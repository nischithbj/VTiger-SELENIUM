package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.seleniumUtility;

public class CreatingNewLeadPage {
	
	@FindBy(name= "firstname")
	private WebElement firstNameTextField;
	
	@FindBy(name= "lastname")
	private WebElement lastNameTextField;
	
	@FindBy(name= "company")
	private WebElement companyTextField;
	
	@FindBy(name= "designation")
	private WebElement titleTextField;
	
	@FindBy(name= "leadsource")
	private WebElement leadsSourceDropDown1;
	
	@FindBy(name= "noofemployees")
	private WebElement noOfEmpTextField;
	
	@FindBy(name= "mobile")
	private WebElement mobileTextField;
	
	@FindBy(name= "email")
	private WebElement emailTextField;
	
	@FindBy(name= "city")
	private WebElement cityTextField;
	
	@FindBy(name= "state")
	private WebElement stateTextField;
	
	@FindBy(name= "country")
	private WebElement countryTextField;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveButton;

	@FindBy(xpath ="//select[@name='leadsource']")
	private WebElement leadsSourceDropDown;
	
	public CreatingNewLeadPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	
	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}



	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}



	public WebElement getCompanyTextField() {
		return companyTextField;
	}



	public WebElement getTitleTextField() {
		return titleTextField;
	}



	public WebElement getLeadsSourceDropDown1() {
		return leadsSourceDropDown1;
	}



	public WebElement getNoOfEmpTextField() {
		return noOfEmpTextField;
	}



	public WebElement getMobileTextField() {
		return mobileTextField;
	}



	public WebElement getEmailTextField() {
		return emailTextField;
	}



	public WebElement getCityTextField() {
		return cityTextField;
	}



	public WebElement getStateTextField() {
		return stateTextField;
	}



	public WebElement getCountryTextField() {
		return countryTextField;
	}



	public WebElement getSaveButton() {
		return saveButton;
	}



	public WebElement getLeadsSourceDropDown() {
		return leadsSourceDropDown;
	}



	/**
	 * this is a business library to create a new lead
	 * @param fName
	 * @param lName
	 * @param company
	 */
	public void getCreateNewLead(String fName,String lName,String company) {
		getFirstNameTextField().sendKeys(fName);
		getLastNameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getSaveButton().click();
		
	}
	
	/**
	 * this is a business library to create a new lead
	 * @param lName
	 * @param company
	 * @param title
	 * @param leadsource
	 * @param noofemployees
	 */
	
	public void getCreateNewLeads(String lName,String company,String title,String leadsource,String noofemployees) {
		
		getLastNameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getTitleTextField().sendKeys(title);
		new seleniumUtility().selectOptionByValue(getLeadsSourceDropDown1(), leadsource);
		getNoOfEmpTextField().sendKeys(noofemployees);
		getSaveButton().click();

}
	
	/**
	 * this is a business library to create a new lead
	 * @param lName
	 * @param company
	 * @param mobile
	 * @param email
	 * @param city
	 * @param state
	 * @param country
	 */
public void getCreateNewLeads(String lName,String company,String mobile,String email,String city,String state,String country) {
		
		getLastNameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getMobileTextField().sendKeys(mobile);
		getEmailTextField().sendKeys(email);
		getCityTextField().sendKeys(city);
		getStateTextField().sendKeys(state);
		getCountryTextField().sendKeys(country);
		getSaveButton().click();
}

	
		
	}
		
	
	