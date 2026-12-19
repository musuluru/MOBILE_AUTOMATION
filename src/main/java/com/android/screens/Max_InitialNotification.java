package com.android.screens;

import org.openqa.selenium.WebElement;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.support.CacheLookup;
import io.appium.java_client.support.PageFactory;

public class Max_InitialNotification {
	
	AndroidDriver driver;
	
	public Max_InitialNotification(AndroidDriver driver) {
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	// ############### Mobile Elements ################
	
	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_icon")
	@CacheLookup private WebElement notifIcon;
	
	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_message")
	@CacheLookup private WebElement notifText;
	
	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
	@CacheLookup private WebElement notifAllow;
	
	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_deny_button")
	@CacheLookup private WebElement notifDismiss;

	// ############## Action Methods ##################
	
	
}
