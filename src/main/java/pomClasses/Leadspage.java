package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Leadspage {
	@FindBy(xpath = "//img[@title=\"Create Lead...\"]")
	private WebElement createLeads;
	
	public Leadspage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCreateLeads() {
		return createLeads;
	}
	
	
	public void clickOnCreateNewLeadIcon(){
		getCreateLeads().click();

}
}