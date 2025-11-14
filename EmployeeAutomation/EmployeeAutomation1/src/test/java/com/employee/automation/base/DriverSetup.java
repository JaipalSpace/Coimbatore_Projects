package com.employee.automation.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import com.employee.automation.utils.ScreenshotUtil;
//import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverSetup {
	
	/*
	 * Utility class for initializing and quitting WebDriver instances.
	 * Supports launching Chrome and Edge browsers based on input.
	 * Automatically captures a screenshot before closing the browser.
	 */
	
    private static WebDriver driver;

    // Launches WebDriver based on specified browser name
    public static WebDriver getDriver(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            //WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            System.out.println("Chrome Browser Launched");
        } else if (browser.equalsIgnoreCase("edge")) {
            //WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
            System.out.println("Edge Browser Launched");
        } else {
            System.out.println("Invalid browser specified in config.properties. Defaulting to Chrome.");
            //WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        return driver;
    }

    // Quits WebDriver session and captures screenshot before closing
    public static void quitDriver(WebDriver driver) {
        if (driver != null) {
            ScreenshotUtil.captureScreenshot(driver, "Before_Browser_Close"); // Capture screenshot before closing
            driver.quit();
            System.out.println("Browser Closed");
            driver = null;
        }
    }
}
