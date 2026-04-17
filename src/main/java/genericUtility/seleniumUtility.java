package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class seleniumUtility {

		/**
		 * 
		 * This method used to accesss the web application;
		 * 
		 * @param driver
		 * @param URL
		 */
		public void accessApplication(WebDriver driver, String url) {
			
			driver.get(url);
		}
		
		
		/**
		 * This Method is used to maximize the Window
		 * @param driver
		 */
		
		public void maximizeWindow(WebDriver driver ) {
			
			driver.manage().window().maximize();
			
		}
		
		
		/**
		 * THis method is used to wait Web Elements implicitily 
		 * @param driver
		 * @param maxTime
		 */
		public void implicityWait(WebDriver driver, int maxTime ) {
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
			
		}
		
		
		
		
		/**
		 * This method is used to wait element explicitly
		 * @param driver
		 * @param maxTime
		 * @param by
		 */
		public void explicityWaitVisiblityOFElements(WebDriver driver, int maxTime, By by) {
			
			
			WebDriverWait wdW = new WebDriverWait(driver, Duration.ofSeconds(maxTime));
			
			wdW.until(ExpectedConditions.visibilityOfElementLocated(by));
			
		}
		
		
		/**
		 * This method is used to refresh the application
		 * @param driver
		 */
		public void refreshWebPage(WebDriver driver) {
			
			driver.navigate().refresh();
			
		}
		
		
		///////////////// ***** Mouse Actions ****///////////////////////////

		
		
		/**
		 * This mouse action method is used to scroll till element visibility
		 * @param driver
		 * @param element
		 */
		public void scrollingOperation(WebDriver driver, WebElement element) {
			
			
			Actions act = new Actions(driver);
			
			act.scrollToElement(element).perform();
			
		}
		
		
		/**
		 * This mouse action method is used for mouse Hovering
		 * @param driver
		 * @param element
		 */
		public void mouseHovering(WebDriver driver, WebElement element) {
			
			Actions act = new Actions(driver);
			
			act.moveToElement(element).perform();
			
		}
		
		
		
		/**
		 * This Mouse action is used to perform double click for the element
		 * @param driver
		 * @param element
		 */
		public void doubleClick(WebDriver driver , WebElement element) {
			
			Actions act = new Actions(driver);
			
			act.doubleClick(element).perform();
		}
		
		
		
		//////////////////////**** Dropdowns ****////////////////
		
		
		/**
		 * This method is used for dropdown by using value of the element
		 * @param dropDownEle
		 * @param value
		 */
		public void selectOptionByValue(WebElement dropDownEle, String value) {
			
			Select sel = new Select(dropDownEle);
			
			sel.selectByValue(value);
		}
		
		
		/**
		 * This method is used for dropdown by using visible text of the element
		 * @param dropDownEle
		 * @param value
		 */
		public void selectOptionByVisibleText(WebElement dropDownEle, String value) {
			
			Select sel = new Select(dropDownEle);
			
			sel.selectByVisibleText(value);
		}
		
		
		
		/**
		 * This method is used for dropdown by using index
		 * @param dropDownEle
		 * @param index
		 */
		public void selectOptionByIndex(WebElement dropDownEle, int index) {
			
			Select sel = new Select(dropDownEle);
			
			sel.selectByIndex(index);
		}
		
		
		
		/////////////////////*Frames***///////////////////
		
		public void switchToFrameUsingINdex(WebDriver driver, int frameIndex) {
			
			driver.switchTo().frame(frameIndex);
			
		}
		public void switchToFrameUsingNameorID(WebDriver driver, String nameORID) {
			
			driver.switchTo().frame(nameORID);
			
		}
		public void switchToFrameUsingFrameEle(WebDriver driver, WebElement element) {
			
			driver.switchTo().frame(element);
			
		}
		
		
		
		
		//////////////////////***Alert***/////////////////////////////
		
		/**
		 * This method is used to accept the alert
		 * @param driver
		 */
		public void acceptAlert(WebDriver driver) {
			
			driver.switchTo().alert().accept();
			
		}
		
		
		/**
		 * This method is used to dismiss the alert
		 * @param driver
		 */
		public void dismissAlert(WebDriver driver) {
			
			driver.switchTo().alert().dismiss();
			
		}
		
		
		
		/////////////////**Multiple Windows****////////////////////////
		
		/**
		 * This method is used to switch to second window
		 * @param driver
		 */
		public void switchToSecondTab(WebDriver driver) {
			
			String pid = driver.getWindowHandle();
			
			Set<String> allIDs = driver.getWindowHandles();
			
			for(String id : allIDs) {
				if(!id.equals(pid)) {
					driver.switchTo().window(pid);
				}
			}
		}
		
		/////////////////**** File Upload *****//////////////////
		
		/**
		 * This method is used for upload the file
		 * @param fileUploadFile
		 * @param filePath
		 */
		public void uploadFile(WebElement fileUploadEle, String filePath) {
			
			fileUploadEle.sendKeys(filePath);
			
		}
		
		
		/////////////*** ScreenShot ****////////////////////
		
		/**
		 * This method is used for taking screenshot of the web page and returns absolute path;
		 * @param driver
		 * @param screenShotName
		 * @return
		 * @throws IOException
		 */
		public String webPageScreenshot(WebDriver driver, String screenShotName) throws IOException {
			
			
			TakesScreenshot ts = (TakesScreenshot)driver;
			
			File src = ts.getScreenshotAs(OutputType.FILE);
			
			File dst = new File(".\\Screenshot\\"+screenShotName+".png");
			
			Files.copy(src, dst);
			
			return dst.getAbsolutePath();
			
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	

}	