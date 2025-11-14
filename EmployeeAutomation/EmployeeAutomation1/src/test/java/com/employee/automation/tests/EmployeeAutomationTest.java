package com.employee.automation.tests;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.employee.automation.base.DriverSetup;
import com.employee.automation.pages.DashboardPage;
import com.employee.automation.pages.EmployeeDetailsPage;
import com.employee.automation.pages.EmployeeValidationPage;
import com.employee.automation.pages.LoginPage;
import com.employee.automation.pages.LogoutPage;
import com.employee.automation.pages.PIMPage;
import com.employee.automation.utils.ConfigReader;
import com.employee.automation.utils.ExcelUtils;
import com.employee.automation.utils.ExtentReportUtil;
import com.employee.automation.utils.ScreenshotUtil;
import com.employee.automation.utils.WaitUtil;

public class EmployeeAutomationTest {

	/*
	 * TestNG-based test class for executing Employee Management scenarios.
	 * Covers end-to-end flow: login, validation, employee creation, editing, logout.
	 * Generates detailed ExtentReports and logs test results back to Excel.
	 */
	
    private WebDriver driver;
    private String excelPath = "src/test/resources/testdata.xlsx";
    private String sheetName = "Sheet1"; // EmployeeData

    @Parameters("browser")
    @BeforeClass
    public void setUp(String browser) {
        ExtentReportUtil.initReport();  // Initialize Extent report
        driver = DriverSetup.getDriver(browser);
        ScreenshotUtil.captureScreenshot(driver, "Browser_Launched");
        driver.manage().window().maximize();
    }

    @Test(priority = 1)
    public void testAddEmployee() {
        ExtentReportUtil.createTest("Add Employee Test").log(Status.INFO, "Starting Add Employee Test");

        String firstName = ExcelUtils.getCellData(excelPath, sheetName, 1, 0);
        String middleName = ExcelUtils.getCellData(excelPath, sheetName, 1, 1);
        String lastName = ExcelUtils.getCellData(excelPath, sheetName, 1, 2);
        String empUsername = ExcelUtils.getCellData(excelPath, sheetName, 1, 3);
        String empPassword = ExcelUtils.getCellData(excelPath, sheetName, 1, 4);
        String empConfirmPassword = ExcelUtils.getCellData(excelPath, sheetName, 1, 4);
        String fullName = firstName + " " + middleName + " " + lastName;

        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage();
        loginPage.loginToApp(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));
        ExtentReportUtil.getTest().log(Status.PASS, "Logged in successfully");

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.goToEmployeeListPage();
        ExtentReportUtil.getTest().log(Status.PASS, "Navigated to Employee List Page");

        EmployeeValidationPage employeeValidator = new EmployeeValidationPage(driver);
        employeeValidator.deleteIfEmployeeExists(fullName);
        ExtentReportUtil.getTest().log(Status.PASS, "Checked and deleted existing employee if present");

        dashboard.goToAddEmployeePage();
        ExtentReportUtil.getTest().log(Status.PASS, "Navigated to Add Employee Page");

        PIMPage pimPage = new PIMPage(driver);
        pimPage.enterEmployeeName(firstName, middleName, lastName);
        ExtentReportUtil.getTest().log(Status.PASS, "Entered employee name");

        pimPage.clickCreateLoginDetails();
        ExtentReportUtil.getTest().log(Status.PASS, "Enabled Create Login Details toggle");

        pimPage.enterLoginDetails(empUsername, empPassword, empConfirmPassword);
        ExtentReportUtil.getTest().log(Status.PASS, "Entered login credentials");

        pimPage.clickSave();
        ExtentReportUtil.getTest().log(Status.PASS, "Clicked Save to add employee");
    }

    @Test(priority = 2)
    public void testEditEmployeeDetails() {
        ExtentReportUtil.createTest("Edit Employee Details Test").log(Status.INFO, "Starting Edit Employee Test");

        // String dob = ExcelUtils.getCellData(excelPath, sheetName, 1, 5);
        String gender = ExcelUtils.getCellData(excelPath, sheetName, 1, 7);
        String maritalStatus = ExcelUtils.getCellData(excelPath, sheetName, 1, 8);

        EmployeeDetailsPage empDetailsPage = new EmployeeDetailsPage(driver);
        // empDetailsPage.setDateOfBirth(dob);
        // ExtentReportUtil.getTest().log(Status.PASS, "Set date of birth");

        empDetailsPage.selectNationality();
        ExtentReportUtil.getTest().log(Status.PASS, "Selected nationality");

        empDetailsPage.selectGender(gender);
        ExtentReportUtil.getTest().log(Status.PASS, "Selected gender");

        empDetailsPage.selectMaritalStatus(maritalStatus);
        ExtentReportUtil.getTest().log(Status.PASS, "Selected marital status");

        empDetailsPage.clickSave();
        ExtentReportUtil.getTest().log(Status.PASS, "Saved updated employee details");

        System.out.println("Employee details updated successfully.");
    }

    @Test(priority = 3)
    public void testLogout() {
        ExtentReportUtil.createTest("Logout Test").log(Status.INFO, "Starting Logout Test");

        LogoutPage logoutPage = new LogoutPage(driver);
        logoutPage.logout();
        ExtentReportUtil.getTest().log(Status.PASS, "Logout action performed");

        System.out.println("User logged out successfully.");
    }

    @AfterMethod
    public void captureResult(ITestResult result) {
        String status;
        if (result.getStatus() == ITestResult.SUCCESS) {
            status = "PASS";
            ExtentReportUtil.getTest().log(Status.PASS, result.getName() + " passed");
        } else if (result.getStatus() == ITestResult.FAILURE) {
            status = "FAIL";
            ExtentReportUtil.getTest().log(Status.FAIL, result.getName() + " failed");
            ExtentReportUtil.getTest().log(Status.FAIL, result.getThrowable());
        } else {
            status = "SKIPPED";
            ExtentReportUtil.getTest().log(Status.SKIP, result.getName() + " skipped");
        }

        ExcelUtils.setCellData(excelPath, sheetName, 1, 9, status);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            WaitUtil.applyImplicitWait(driver, 10);
            DriverSetup.quitDriver(driver);
        }
        ExtentReportUtil.flushReport();
    }
}
