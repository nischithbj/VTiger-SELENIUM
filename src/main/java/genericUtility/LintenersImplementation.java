package genericUtility;
import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;



public class LintenersImplementation implements ITestListener{

	ExtentReports reports;

	ExtentTest test;

	javaUtility jutil = new javaUtility();

	String dateTimeStamp = jutil.getCalendarDetails("dd-MM-YYYY hh-mm-ss");

	

	

	@Override

	public void onTestStart(ITestResult result) {

		String methodName = result.getMethod().getMethodName();

		System.out.println(methodName+"--on test start executed");

		

		//creating fields for every @test method in the report

		test= reports.createTest(methodName);

	}



	@Override

	public void onTestSuccess(ITestResult result) {

		String methodName = result.getMethod().getMethodName();

		System.out.println(methodName+"--on test success executed");

		

		//logging the status as PASS for the test method 

				test.log(Status.PASS, methodName+"--successfully executed");

	}



	@Override

	public void onTestFailure(ITestResult result) {

		String methodName = result.getMethod().getMethodName();

		System.out.println(methodName+"--on Test failure executed");

		

		//logging the status as FAIL for the test method 

		test.log(Status.FAIL, methodName+"--failed");

		test.log(Status.INFO, result.getThrowable());

		

//		JavaUtility jutil = new JavaUtility();

//		String dateTimeStamp = jutil.getCalendarDetails("dd-MM-YYYY hh-mm-ss");

		String screenshotName = methodName+"-"+dateTimeStamp;

		

		seleniumUtility sutil = new seleniumUtility();

		try {

			

			String path = sutil.webPageScreenshot(BaseClass.sDriver, screenshotName);

			

			//sutil.webPageScreenshot(BaseClass.sDriver, screenshotName);

			test.addScreenCaptureFromPath(path);

			

		}

		catch(IOException e) {

			

			e.printStackTrace();

		}

	}



	@Override

	public void onTestSkipped(ITestResult result) {

		String methodName = result.getMethod().getMethodName();

		System.out.println(methodName+"--on test skipped executed");

		

		//logging the status as SKIPPED for the test method 

		test.log(Status.SKIP, methodName+"--skipped");

	}



	@Override

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

		

	}



	@Override

	public void onTestFailedWithTimeout(ITestResult result) {

		

	}



	@Override

	public void onStart(ITestContext context) {

		

		System.out.println("on start executed");

		

		//configuring the extent report

		ExtentSparkReporter reporter = new ExtentSparkReporter(".\\ Extent_Reports\\report-"+dateTimeStamp+".html");

		reporter.config().setDocumentTitle("Extent report");

		reporter.config().setDocumentTitle("Vtiger report");

		reporter.config().setTheme(Theme.STANDARD);

		

		//generate an empty report

		reports = new ExtentReports();

		reports.attachReporter(reporter);

		reports.setSystemInfo("Base URL", "http://localhost:8888");

		reports.setSystemInfo("Base browser", "chrome");

		reports.setSystemInfo("Base platform", "Windows");

		reports.setSystemInfo("test engineer", "pranush");

	}



	@Override

	public void onFinish(ITestContext context) {
	

		System.out.println("on finish executed");

		reports.flush();

	}

}