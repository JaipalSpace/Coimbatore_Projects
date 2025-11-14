package com.employee.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.employee.automation.utils.ScreenshotUtil;
import com.employee.automation.utils.WaitUtil;

public class DashboardPage {

	/*
	 * Page Object class for the main Dashboard view of the OrangeHRM system.
	 * Handles navigation to core modules like Add Employee and Employee List.
	 * Centralizes UI interaction from the top-level menu for streamlined test flow.
	 */
	
    private WebDriver driver;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(linkText = "Add Employee")
    private WebElement addEmployeeMenu;

    @FindBy(xpath = "//a[@href='/web/index.php/pim/viewPimModule']")
    private WebElement pimModuleLink;

    @FindBy(xpath = "//a[text()='Employee List']")
    private WebElement employeeListLink;

    // Navigate from dashboard to Add Employee screen
    public void goToAddEmployeePage() {
        WaitUtil.waitForClickability(driver, pimMenu).click();
        ScreenshotUtil.captureScreenshot(driver, "Navigated_To_PIM");

        WaitUtil.waitForClickability(driver, addEmployeeMenu).click();
        ScreenshotUtil.captureScreenshot(driver, "Navigated_To_AddEmployee");
    }

    // Navigate from dashboard to Employee List screen
    public void goToEmployeeListPage() {
        WaitUtil.waitForClickability(driver, pimMenu).click();
        ScreenshotUtil.captureScreenshot(driver, "Navigated_To_PIM");       
    }
}
