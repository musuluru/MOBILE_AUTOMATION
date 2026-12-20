package com.android.screens;

import com.android.utils.AndroidActions;
import org.openqa.selenium.WebElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.support.CacheLookup;
import io.appium.java_client.support.PageFactory;

public class Max_InitialNotification extends AndroidActions {

    AndroidDriver driver;

    public Max_InitialNotification(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // ############### Mobile Elements ################

    @AndroidFindBy(id = "com.android.permissioncontroller:id/permission_icon")
    @CacheLookup
    private WebElement notifIcon;

    @AndroidFindBy(id = "com.android.permissioncontroller:id/permission_message")
    @CacheLookup
    private WebElement notifText;

    @AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
    @CacheLookup
    private WebElement allowButton;

    @AndroidFindBy(id = "com.android.permissioncontroller:id/permission_deny_button")
    @CacheLookup
    private WebElement dontAllowButton;

    // ############## Action Methods ##################

    /**
     * @return boolean true if element present
     * 
     */
    public boolean verifyNotificationIcon() {
    	System.out.println("Icon present validation");
        return verifyElementPresentAction(notifIcon, driver);
    }

    public String verifyNotificationText() {
    	System.out.println("Notification text present validation");
        return getVisibleTextAction(notifText, driver);
    }

    public Max_HomeScreen clickOnAllowButton() {
    	System.out.println("Allow Button Clicking");
        tapOnElementAction(allowButton, driver);
        return new Max_HomeScreen(driver);
    }

    public Max_HomeScreen clickOnDontAllowButton() {
    	System.out.println("Dont allow button clicking");
        tapOnElementAction(dontAllowButton, driver);
        return new Max_HomeScreen(driver);
    }

}
