package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(name = "mobileNumber")
	WebElement phoneNumberField;
	
	@FindBy(xpath = "//button[text()='Continue']")
	WebElement continueButton;
	
	@FindBy(xpath = "//button[text()='Verify']")
	WebElement verifyButton;
	
	public void enterPhoneNumber(String phoneNumberText) {
		elementUtils.enterTextIntoElement(phoneNumberField, phoneNumberText);
	}
	
	public void clickOnContinueButton()  {
		elementUtils.clickOnElementAndHardWait(continueButton,30000);
	}
	
	public void clickOnVerifyButton() {
		elementUtils.clickOnElement(verifyButton);
	}
	
}
