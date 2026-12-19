package com.android.utils;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;

/**
 * This class consist of Custom Android Actions along with the default Android actions
 */
public class AndroidActions {
	
	/**
	 * @param ele
	 * @param driver
	 * @return
	 */
	public boolean verifyElementPresentAction(WebElement ele, AndroidDriver driver) {
		try{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(ExpectedConditions.visibilityOf(ele));
			return true;
		}
		catch (Exception e){
			e.printStackTrace();
			return false;
		}
	}
	
	/**
	 * @param ele
	 * @param driver
	 * @return
	 */
	public boolean verifyElementClickableAction(WebElement ele, AndroidDriver driver) {
		try{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(ele));
			return true;
		}
		catch (Exception e){
			e.printStackTrace();
			return false;
		}
	}
	
	/**
	 * @param ele
	 * @param driver
	 * @return
	 */
	public String getVisibleTextAction(WebElement ele, AndroidDriver driver){
		if(verifyElementPresentAction(ele,driver)){
			return ele.getText();
		}
		return null;
	}
	
	/**
	 * @param ele
	 * @param driver
	 */
	public void tapOnElementAction(WebElement ele, AndroidDriver driver){
		if(verifyElementClickableAction(ele, driver)){
			ele.click();
		}
	}
	
	/**
	 * @param ele
	 * @param driver
	 */
	public void swipeAction(WebElement ele, AndroidDriver driver){

	}
}
