package com.android.screens;

import com.android.utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.support.CacheLookup;
import io.appium.java_client.support.PageFactory;
import org.openqa.selenium.WebElement;

public class Max_HomeScreen extends AndroidActions {

    AndroidDriver driver;

    public Max_HomeScreen(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // ############### Mobile Elements ################

    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='brands_v2_layout_dark_header_logo']")
    @CacheLookup
    private WebElement maxHomeScreenLogo;

    // ############### Action Methods ################

    public boolean verifyMaxLogoPresent(){
        return verifyElementPresentAction(maxHomeScreenLogo, driver);
    }
}
