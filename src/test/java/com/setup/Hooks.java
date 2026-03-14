package com.setup;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class Hooks extends SetupDriver {
	
	public WebDriver driver;
	
	@Parameters("browser")
	@BeforeMethod
	public void setup(String browserName) {
		
		driver = openBrowserAndApplication(browserName);
		
	}
	
	@AfterMethod
	public void tearDown() {
		
		driver.quit();
		
	}

}
