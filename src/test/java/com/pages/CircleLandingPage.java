package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CircleLandingPage extends BasePage {
	
	WebDriver driver;
	
	public CircleLandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//span[text()='Get Circle Membership']/parent::button")
	WebElement getCircleMembershipButton;
	
	public void clickOnGetCircleMembershipButton() {
		elementUtils.clickOnElement(getCircleMembershipButton);
	}

}
