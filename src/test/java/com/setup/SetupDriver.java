package com.setup;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.pages.CircleLandingPage;
import com.pages.HomePage;
import com.pages.LoginPage;
import com.pages.PaymentForCirlcleSubscriptionPage;
import com.parameter.PropertyReader;

public class SetupDriver {
	
	public Properties prop;
	WebDriver driver;
	public HomePage homePage;
	public LoginPage loginPage;
	public CircleLandingPage circleLandingPage;
	public PaymentForCirlcleSubscriptionPage paymentForCirlcleSubscriptionPage;
	
	public WebDriver openBrowserAndApplication(String browser) {
		
		prop = PropertyReader.loadPropertiesFile();
		
		String browserName = prop.getProperty("browser");
		//String browserName = browser;
		
		if(browserName.equalsIgnoreCase("chrome")) {
			
			driver = new ChromeDriver();
			
		}else if(browserName.equalsIgnoreCase("edge")) {
			
			driver = new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(prop.getProperty("url"));
		
		return driver;
		
	}

}
