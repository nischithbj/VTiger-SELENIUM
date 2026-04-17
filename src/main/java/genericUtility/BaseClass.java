package genericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import pomClasses.HomePage;
import pomClasses.LoginPage;

public class BaseClass {
public WebDriver driver;
public static WebDriver sDriver; //used for listener
public propertiesUtility putil=new propertiesUtility();
public seleniumUtility sutil= new seleniumUtility();
public ExcelUtility eutil= new ExcelUtility();

@BeforeSuite(alwaysRun=true)
public void bsConfig1()
{
	System.out.println("JDBC connections");
}
@Parameters("browser")
@BeforeClass(alwaysRun = true)
public void bsConfig(@Optional("chrome") String BROWSER) throws IOException {

    if (BROWSER.equals("chrome")) {
        driver = new ChromeDriver();
    }	
    else if (BROWSER.equals("edge")) {
    	System.setProperty("webdriver.edge.driver", ".\\src\\main\\resources\\Driver\\msedgedriver.exe");
        driver = new EdgeDriver();
    }
    else if (BROWSER.equals("firefox")) {
        driver = new FirefoxDriver();
    }
    else {
    	 driver = new ChromeDriver();
    	 
    }
   
      sDriver =driver;
    String url = putil.getDataFromproperties("url");

    sutil.accessApplication(driver, url);
    sutil.maximizeWindow(driver);
    sutil.implicityWait(driver, 15);
}



@BeforeMethod(alwaysRun=true)
public void bmconfig() throws IOException{
	String UN = putil.getDataFromproperties("username");
	String PWD = putil.getDataFromproperties("password");
	LoginPage lp = new LoginPage(driver);
	lp.LoginApplication(UN, PWD);
	System.out.println("login done successfully");
}
@AfterMethod(alwaysRun=true)
public void amConfig() {
	HomePage hp = new HomePage(driver);
	hp.signOutOption(driver);
	System.out.println("logout done successfully");	
}
@AfterClass(alwaysRun=true)
public void acConfig() {
	driver.quit();
	System.out.println("browser closed successfully");
}
@AfterSuite(alwaysRun=true)
public void asconfig() {
	System.out.println("Db connection closed");
}
}
