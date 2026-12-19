package com.android.manage.driver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class DriverManage {

	public static AndroidDriver driver;

	public static AndroidDriver getDriver() throws MalformedURLException {

		String execution = System.getProperty("execution", "local");

		UiAutomator2Options options = new UiAutomator2Options();

		options.setPlatformName("Android");
		options.setAutomationName("UiAutomator2");

		if (execution.equalsIgnoreCase("browserstack")) {

			// BrowserStack credentials from environment variables
			String username = System.getenv("BROWSERSTACK_USERNAME");
			String accessKey = System.getenv("BROWSERSTACK_ACCESS_KEY");

			if (username == null || accessKey == null) {
				throw new IllegalStateException("BrowserStack credentials are missing");
			}

			// BrowserStack device configuration
			options.setDeviceName("Samsung Galaxy S23");
			options.setPlatformVersion("13.0");

			// Uploaded application ID ########################## ****************** ##################
			options.setApp("bs://15144026a158bd59ddbf2cebc6aa10ef21d39d03");

			Map<String, Object> bstackOptions = new HashMap<>();
			bstackOptions.put("userName", username);
			bstackOptions.put("accessKey", accessKey);
			bstackOptions.put("projectName", "MOBILE_TEST_AUTOMATION");
			bstackOptions.put("buildName", "Jenkins Build");
			bstackOptions.put("sessionName", "MaxFashion Test");

			options.setCapability("bstack:options", bstackOptions);

			driver = new AndroidDriver(new URL("https://hub-cloud.browserstack.com/wd/hub"), options);

		} else {

			// Local Android emulator configuration
			options.setDeviceName("REALME_11PRO");
			options.setUdid("emulator-5554");

			options.setApp(
					"/Users/kranthimusuluru/eclipse-workspace/MOBILE_TEST_AUTOMATION/src/test/resources/com/android/apk/MaxFashion.apk");

			options.setAppPackage("com.applications.max");
			options.setAppActivity("com.applications.max/com.react_native_app_in.DefaultAppIcon");

			driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
		}

		return driver;
	}

	public static void tearDriver() {

		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}
}
