package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class swaglabpage {
	
	WebDriver driver;
	
	@FindBy(id ="user-name")
	WebElement sname;
	
	@FindBy(id ="password")
	WebElement spass;
	
	@FindBy(id ="login-button")
	WebElement slogin;
	
	@FindBy(xpath ="/html/body/div/div[2]/div[2]/div/div[2]/div/div[1]/div[3]/button")
	WebElement product1;
	
	@FindBy(xpath ="/html/body/div/div[2]/div[2]/div/div[2]/div/div[2]/div[3]/button")
	WebElement product2;
	
	@FindBy(xpath ="/html/body/div/div[2]/div[2]/div/div[2]/div/div[3]/div[3]/button")
	WebElement product3;
	
	@FindBy(xpath ="/html/body/div/div[2]/div[2]/div/div[2]/div/div[4]/div[3]/button")
	WebElement product4;
	
	@FindBy(xpath ="//*[@id=\"inventory_container\"]/div/div[5]/div[3]/button")
	WebElement product5;
	
	@FindBy(xpath ="//*[@id=\"inventory_container\"]/div/div[6]/div[3]/button")
	WebElement product6;
	
	@FindBy(xpath = "//*[@id=\"shopping_cart_container\"]/a/span")
	WebElement cart;
	
	@FindBy(xpath = "//*[@id=\"cart_contents_container\"]/div/div[2]/a[2]")
	WebElement checkout;
	
	@FindBy(id = "first-name")
	WebElement fname;
	
	@FindBy(id = "last-name")
	WebElement lname;
	
	@FindBy(id = "postal-code")
	WebElement postal;
	
	@FindBy(xpath = "//*[@id=\"checkout_info_container\"]/div/form/div[2]/input")
	WebElement submit;
	
	@FindBy(xpath ="//*[@id=\"checkout_summary_container\"]/div/div[2]/div[8]/a[2]")
	WebElement finish;
	
	@FindBy(xpath ="//*[@id=\"menu_button_container\"]/div/div[3]/div/button")
	WebElement button;
	
	@FindBy(xpath ="//*[@id=\"logout_sidebar_link\"]")
	WebElement slogout;
	
	
	public swaglabpage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void setValue(String name, String pass)
	{
		sname.sendKeys(name);
		spass.sendKeys(pass);
	}
	
	public void login()
	{
		slogin.click();
	}
	
	public void product()
	{
		product1.click();
		product2.click();
		product3.click();
		product4.click();
		product5.click();
		product6.click();
	}
	
	public void addCart()
	{
		cart.click();
	}
	
	public void checkOut(String finame,String laname, String zip)
	{
		checkout.click();
		fname.sendKeys(finame);
		lname.sendKeys(laname);
		postal.sendKeys(zip);
		submit.click();
		finish.click();
	}
	
	public void logout()
	{
		button.click();
		slogout.click();
	}
}
