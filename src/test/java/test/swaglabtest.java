package test;

import org.testng.annotations.Test;

import base.baseclass;
import page.swaglabpage;
import utilitie.utilities;

public class swaglabtest extends baseclass {
	
	@Test
	public void verifyLogin() throws InterruptedException
	{
		swaglabpage ob = new swaglabpage(driver);
		String xl = "C:\\Users\\Adithyan S K\\Desktop\\Selenium Automation\\Book1.xlsx";
		String Sheet ="Sheet1";
		int rowCount = utilities.getRowCount(xl, Sheet);
		System.out.println(rowCount);
		
		for(int i = 0; i <= rowCount; i++)
		{
			int cellCount = utilities.getCellCount(xl, Sheet, rowCount);
			System.out.println("cell count: " + cellCount);
			for(int j = 0; j < cellCount; j+=2)
			{
				String name = utilities.getCellValue(xl, Sheet, i, j);
				System.out.println("user name = " + name);
				
				String pass = utilities.getCellValue(xl, Sheet, i, j + 1);
				System.out.println("password = " + pass);
				
				ob.setValue(name, pass);
				ob.login();
				
				Thread.sleep(2000);
				if(driver.getCurrentUrl().equals("https://www.saucedemo.com/v1/inventory.html"))
				{
					System.out.println("logged in suucessfully");
				}
				else
				{
					driver.get("https://www.saucedemo.com/v1/index.html");
				}
			}
		}
		
		ob.product();
		
		ob.addCart();
		
		ob.checkOut("charlie","lee","luminar");
		
		ob.logout();
		
	}
}
