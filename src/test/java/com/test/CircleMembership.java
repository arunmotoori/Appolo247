package com.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pages.CircleLandingPage;
import com.pages.HomePage;
import com.pages.LoginPage;
import com.pages.PaymentForCirlcleSubscriptionPage;
import com.parameter.DataProviders;
import com.parameter.ExcelReader;
import com.setup.Hooks;



public class CircleMembership extends Hooks {
	
	@Test(priority=1)
	public void getCircleMembershipPlanFor3Months() {
		
		homePage = new HomePage(driver);

		homePage.closeLightBoxAd(15);
		 
		homePage.clickOnLoginOption();
		
		loginPage = new LoginPage(driver);
		loginPage.enterPhoneNumber(ExcelReader.getData("MobileNumber"));
		loginPage.clickOnContinueButton();
		loginPage.clickOnVerifyButton();
		
		homePage = new HomePage(driver);
		homePage.clickOnCircleMembership();
		
		circleLandingPage = new CircleLandingPage(driver);
		circleLandingPage.clickOnGetCircleMembershipButton();
		
		paymentForCirlcleSubscriptionPage = new PaymentForCirlcleSubscriptionPage(driver);
		paymentForCirlcleSubscriptionPage.clickOnFor3MonthsOption();
		
		Assert.assertEquals(paymentForCirlcleSubscriptionPage.getLabelFromProceedToPayButton(),"PROCEED TO PAY — RS. 99.00");
		
	}
	
	
	@Test(priority=2)
	public void getCircleMembershipPlanFor6Months() {
		
		homePage = new HomePage(driver);

		homePage.closeLightBoxAd(15);
		 
		homePage.clickOnLoginOption();
		
		loginPage = new LoginPage(driver);
		loginPage.enterPhoneNumber(ExcelReader.getData("MobileNumber"));
		loginPage.clickOnContinueButton();
		loginPage.clickOnVerifyButton();
		
		homePage = new HomePage(driver);
		homePage.clickOnCircleMembership();
		
		circleLandingPage = new CircleLandingPage(driver);
		circleLandingPage.clickOnGetCircleMembershipButton();
		
		paymentForCirlcleSubscriptionPage = new PaymentForCirlcleSubscriptionPage(driver);
		paymentForCirlcleSubscriptionPage.clickOnFor6MonthsOption();
		
		Assert.assertEquals(paymentForCirlcleSubscriptionPage.getLabelFromProceedToPayButton(),"PROCEED TO PAY — RS. 149.00");
		
	}
	
	//Intentionally failing the test - For Screenshot in ExtentReport demo
	@Test(priority=3)
	public void getCircleMembershipPlanFor12Months() {
		
		homePage = new HomePage(driver);

		homePage.closeLightBoxAd(15);
		 
		homePage.clickOnLoginOption();
		
		loginPage = new LoginPage(driver);
		loginPage.enterPhoneNumber(ExcelReader.getData("MobileNumber"));
		loginPage.clickOnContinueButton();
		loginPage.clickOnVerifyButton();
		
		homePage = new HomePage(driver);
		homePage.clickOnCircleMembership();
		
		circleLandingPage = new CircleLandingPage(driver);
		circleLandingPage.clickOnGetCircleMembershipButton();
		
		paymentForCirlcleSubscriptionPage = new PaymentForCirlcleSubscriptionPage(driver);
		paymentForCirlcleSubscriptionPage.clickOnFor12MonthsOption();
		
		Assert.assertEquals(paymentForCirlcleSubscriptionPage.getLabelFromProceedToPayButton(),"PROCEED TO PAY — RS. 199.00 ABC");
		
	}
	
	//Data Driven Test Demo
	@Test(priority=4,dataProvider="loginCredentialsSupplier",dataProviderClass=DataProviders.class)
	public void getCircleMembershipPlanFor3MonthsWithDifferentNumbers(String mobileNumber) {
		
		homePage = new HomePage(driver);

		homePage.closeLightBoxAd(15);
		 
		homePage.clickOnLoginOption();
		
		loginPage = new LoginPage(driver);
		loginPage.enterPhoneNumber(mobileNumber);
		loginPage.clickOnContinueButton();
		loginPage.clickOnVerifyButton();
		
		homePage = new HomePage(driver);
		homePage.clickOnCircleMembership();
		
		circleLandingPage = new CircleLandingPage(driver);
		circleLandingPage.clickOnGetCircleMembershipButton();
		
		paymentForCirlcleSubscriptionPage = new PaymentForCirlcleSubscriptionPage(driver);
		paymentForCirlcleSubscriptionPage.clickOnFor3MonthsOption();
		
		Assert.assertEquals(paymentForCirlcleSubscriptionPage.getLabelFromProceedToPayButton(),"PROCEED TO PAY — RS. 99.00");
		
	}


}
