package com.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementUtils {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public ElementUtils(WebDriver driver) {
		this.driver = driver;
	}
	
	public String getTextFromElement(WebElement element) {
		if(element.isDisplayed()) {
			return element.getText();
		}
		return "";
	}
	
	public void clickOnElement(WebElement element) {
		if(element.isDisplayed() && element.isEnabled()) {
			element.click();
		}
	}
	
	public void clickOnElementAndHardWait(WebElement element,int time) {
		if(element.isDisplayed() && element.isEnabled()) {
			element.click();
			try {
				Thread.sleep(time);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	public void scrollToElementAndClick( WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(element));

        element.click();
    }
	
	public void safeClick(By locator){

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);

	    try{
	        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	    }
	    catch(Exception e){
	        js.executeScript("arguments[0].click();", element);
	    }
	}
	
	public void enterTextIntoElement(WebElement element,String text) {
		if(element.isDisplayed() && element.isEnabled()) {
			element.clear();
			element.sendKeys(text);
		}
	}
	
	public void waitForElementAndClick(By by,int time) {
		wait = new WebDriverWait(driver,Duration.ofSeconds(time));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		if(element.isEnabled()) {
			element.click();
		}
	}
	
	public void clickElementInsideShadowDom(By shadowHostLocator, By elementLocator, int time) {

	    wait = new WebDriverWait(driver, Duration.ofSeconds(time));

	    WebElement shadowHost = wait.until(
	            ExpectedConditions.presenceOfElementLocated(shadowHostLocator)
	    );
	    
	    SearchContext shadowRoot = shadowHost.getShadowRoot();
	    
	    WebElement element = shadowRoot.findElement(elementLocator);

	    if (element.isDisplayed() && element.isEnabled()) {
	        element.click();
	    }
	}

}
