package com.employee.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.employee.automation.utils.ConfigReader;
import com.employee.automation.utils.ScreenshotUtil;
import com.employee.automation.utils.WaitUtil;

public class LoginPage {

	/*
	 * Page Object class for handling login functionality of the OrangeHRM application.
	 * Encapsulates username/password input and login submission with screenshot capture.
	 * Fetches the login URL from config properties for environment flexibility.
	 */
	
    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    // Navigate to login page using base URL from config
    public void openLoginPage() {
        driver.get(ConfigReader.getProperty("baseUrl"));
        ScreenshotUtil.captureScreenshot(driver, "LoginPage_Opened");
    }

    // Enter credentials and click login
    public void loginToApp(String username, String password) {
        WaitUtil.waitForVisibility(driver, usernameField).clear();
        usernameField.sendKeys(username);
        ScreenshotUtil.captureScreenshot(driver, "Username_Entered");

        WaitUtil.waitForVisibility(driver, passwordField).clear();
        passwordField.sendKeys(password);
        ScreenshotUtil.captureScreenshot(driver, "Password_Entered");

        WaitUtil.waitForClickability(driver, loginButton).click();
        ScreenshotUtil.captureScreenshot(driver, "Login_Clicked");
    }
}



