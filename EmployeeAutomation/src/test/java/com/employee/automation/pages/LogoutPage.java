package com.employee.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.employee.automation.utils.ScreenshotUtil;
import com.employee.automation.utils.WaitUtil;

public class LogoutPage {

	/*
	 * Page Object class for handling logout functionality in the OrangeHRM application.
	 * Interacts with the user dropdown to locate and trigger logout action.
	 * Captures screenshots at each step for better traceability in test reports.
	 */
	
    private WebDriver driver;

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    // Locators

    @FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
    private WebElement userProfileDropdown;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logoutButton;

    // Perform logout action
    public void logout() {
        WaitUtil.waitForClickability(driver, userProfileDropdown).click();
        System.out.println("User profile dropdown opened");
        ScreenshotUtil.captureScreenshot(driver, "User Loging out");

        WaitUtil.waitForClickability(driver, logoutButton).click();
        System.out.println("User Logged out");
        
    }
}


