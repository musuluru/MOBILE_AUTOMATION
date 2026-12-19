package com.android.manage.driver;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManage {
//    static String udid = System.getProperty("udid");
//    static String deviceName = System.getProperty("deviceName");
//    static String appPath = System.getProperty("app");
	
	public static AndroidDriver  driver;

    public static AndroidDriver getDriver() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("REALME_11PRO");
        options.setUdid("emulator-5554");
        options.setApp("/Users/kranthimusuluru/eclipse-workspace/MOBILE_TEST_AUTOMATION/src/test/resources/com/android/apk/MaxFashion.apk");
        options.setAppPackage("com.applications.max");
        options.setAppActivity("com.applications.max/com.react_native_app_in.DefaultAppIcon");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
        return driver;
    }
    
    public static void tearDriver() {
    	if(driver!=null) {
    		driver.quit();
    	}
    	
    }

}
