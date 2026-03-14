package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.utils.ElementUtils;

public class BasePage {
	
	WebDriver driver;
	ElementUtils elementUtils;
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
		elementUtils = new ElementUtils(driver);
		PageFactory.initElements(driver,this);
	}

}
