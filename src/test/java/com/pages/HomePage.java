package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {
	
	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//span[text()='Login']")
	WebElement loginOption;

	By circleMembershipOption = By.linkText("Circle Membership");
	
	By shadowHost = By.tagName("ct-web-popup-imageonly");
	By closeOption = By.id("close");
	
	public void clickOnCircleMembership() {
		elementUtils.safeClick(circleMembershipOption);
	}
	
	public void clickOnLoginOption() {
		elementUtils.clickOnElement(loginOption);
	}
	
	public void closeLightBoxAd(int time) {
		elementUtils.clickElementInsideShadowDom(shadowHost, closeOption, time);
	}

}
