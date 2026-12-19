package com.android.tests;

import java.net.MalformedURLException;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.android.manage.driver.DriverManage_Local;
import com.android.screens.Max_HomeScreen;
import com.android.screens.Max_InitialNotification;

import io.appium.java_client.android.AndroidDriver;

public class InitNotificationTest {
    AndroidDriver driver;
    Max_InitialNotification initNotif;

    @BeforeMethod
    public void setDriverConfig() throws MalformedURLException {
        driver = DriverManage_Local.getDriver();
        initNotif = new Max_InitialNotification(driver);

    }

    @Test
    public void verifyNotificationIconPresentTest() {
        boolean eleStatus = initNotif.verifyNotificationIcon();
        Assert.assertTrue(eleStatus);
    }

    @Test
    public void verifyNotificationTextPresentTest() {
        String notifText = initNotif.verifyNotificationText();
        Assert.assertEquals(notifText, "Allow Max Fashion to send you notifications?");
    }

    @Test
    public void verifyNotificationAllowTest() {
        Max_HomeScreen maxHm = initNotif.clickOnAllowButton();
       boolean status =  maxHm.verifyMaxLogoPresent();
       Assert.assertTrue(status);

    }

    @Test
    public void verifyNotificationNotAllowTest() {
        Max_HomeScreen maxHm = initNotif.clickOnDontAllowButton();
        boolean logoStatus = maxHm.verifyMaxLogoPresent();
        Assert.assertTrue(logoStatus);
    }
    @AfterMethod
    public void tearDriver() {
    	DriverManage_Local.tearDriver();
    }
}
