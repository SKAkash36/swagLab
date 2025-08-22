package test;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import base.baseclass;

public class swagreport extends baseclass {
	
	WebDriver driver;
	ExtentSparkReporter reporters;
	ExtentReports extent;
	ExtentTest test;
	
	@BeforeTest
	public void before()
	{
		reporters = new ExtentSparkReporter("C:\\Users\\Adithyan S K\\eclipse-workspace\\swaglab\\report");
		reporters.config().setDocumentTitle("swag lab report");
		reporters.config().setDocumentTitle("Function test");
		reporters.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(reporters);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("os", "Windows11");
		extent.setSystemInfo("Tester name", "me");
		extent.setSystemInfo("browser name", "chrome");
	}
	
	@Test
	public void titleVerification()
	{
		test = extent.createTest("title verification");
		String exp = "Swag Labs";
		String act = driver.getTitle();
		Assert.assertEquals(act, exp);
	}
	
	@Test
	public void titleDisplay()
	{
		
	}
	
	@AfterTest
	public void after()
	{
		extent.flush();
	}
	
	@AfterMethod
	public void close(ITestResult result) throws IOException
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL,"test case failed is " + result.getName());
			test.log(Status.FAIL, "test case failed is " + result.getThrowable());
			
			String screenshotPath =screenhotMethod(driver,result.getName());
			test.addScreenCaptureFromPath(screenshotPath);
		}
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.FAIL,"test case skipped is " + result.getName());
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "test case passed is " + result.getName());
		}
	}
	
	public static String screenhotMethod(WebDriver driver,String screenshotname) throws IOException
	{
		File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destination = "C:\\Users\\Adithyan S K\\eclipse-workspace\\swaglab\\screenshot" + screenshotname + ".png";
		FileHandler.copy(src, new File(destination));
		return destination;
	}
	
	
}
