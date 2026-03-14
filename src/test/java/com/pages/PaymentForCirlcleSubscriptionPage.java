package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentForCirlcleSubscriptionPage extends BasePage {
	
	WebDriver driver;
	
	public PaymentForCirlcleSubscriptionPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//p[contains(normalize-space(),'3 Months')]/ancestor::li")
	WebElement for3MonthsOption;
	
	@FindBy(xpath = "//p[contains(normalize-space(),'6 Months')]/ancestor::li")
	WebElement for6MonthsOption;
	
	@FindBy(xpath = "//p[contains(normalize-space(),'12 Months')]/ancestor::li")
	WebElement for12MonthsOption;
	
	@FindBy(xpath = "//button[@title='Proceed to pay bill']/span")
	WebElement proceedToPayButton;
	
	public void clickOnFor3MonthsOption() {
		elementUtils.clickOnElement(for3MonthsOption);
	}
	
	public void clickOnFor6MonthsOption() {
		elementUtils.clickOnElement(for6MonthsOption);
	}
	
	public void clickOnFor12MonthsOption() {
		elementUtils.clickOnElement(for12MonthsOption);
	}
	
	public String getLabelFromProceedToPayButton() {
		return elementUtils.getTextFromElement(proceedToPayButton);
	}

}
