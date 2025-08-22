package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;

public class baseclass {
	
	public WebDriver driver;
	public String url ="https://www.saucedemo.com/v1/index.html";
	
	@BeforeMethod
	public void start()
	{
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	
}
