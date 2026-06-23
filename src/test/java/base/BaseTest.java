package base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utils.ExtentManager;
import utils.Screenshortutil;

public class BaseTest {
	
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;
	
	@BeforeMethod
	public void setUp(Method method)
	{
		extent = ExtentManager.getInstance();
		test=extent.createTest(method.getName());
		
		playwright =Playwright.create();
		browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		page=browser.newPage();
		//page.setDefaultTimeout(4000);
	}
	
	@AfterMethod
	public void tearDown(ITestResult result)
	{
		//Report
		if(result.getStatus()==ITestResult.FAILURE) {
			test.fail(result.getThrowable());
			String screenshotPath=Screenshortutil.takeScreenshot(page, result.getName());
			
			String projectPath=System.getProperty("user.dir");
			String absoluteScreenshotPath=projectPath+"/"+screenshotPath;
					
			test.addScreenCaptureFromPath(absoluteScreenshotPath,"Screenshot");
			//test.addScreenCaptureFromBase64String(screenshotPath);
			
		}else if(result.getStatus()==ITestResult.SUCCESS){
			test.pass("Test Passed");
		}else {
			test.skip("test skipped");
		}
		extent.flush();
		
		//Browser
		if(browser!=null) browser.close();
		if(playwright!=null) playwright.close();
	}

}
