package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//Declaring the webelements
	
	@FindBy(name = "user_name")
	private WebElement userNameTextField;
	@FindBy(name = "user_password")
	private WebElement userPasswordTextField;
	@FindBy(id="submitButton")
	private WebElement loginButton;
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements( driver,this);
		
	}

	public WebElement getUserNameTextField() {
		return userNameTextField;
	}

	public WebElement getUserPasswordTextField() {
		return userPasswordTextField;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}
	
	
	public void  LoginApplication(String un, String pwd)
	{
		getUserNameTextField().sendKeys(un);
		getUserPasswordTextField().sendKeys(pwd);
		getLoginButton().click();
		
	}
	
}
