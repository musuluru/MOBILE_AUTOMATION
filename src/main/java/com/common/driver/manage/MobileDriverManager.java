package com.common.driver.manage;

import java.net.MalformedURLException;
import java.net.URL;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class MobileDriverManager {
	
	
	public void AndroidDriverSetup() throws MalformedURLException {
		
		UiAutomator2Options options = new UiAutomator2Options()
			    .setPlatformName("Android")
			    .setAutomationName("UiAutomator2")
			    .setDeviceName("Pixel_6")
			    .setApp("./src/test/resources/com/android/apk/MaxFashion.apk")
		        .setAppPackage("com.applications.max")
		        .setAppActivity("com.applications.max.MainActivity")
		        .setAutoGrantPermissions(true);
		
		
		AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
		// Run actions here, then close the session:
		
		
		driver.quit();
		
		
	}
	
	

}
