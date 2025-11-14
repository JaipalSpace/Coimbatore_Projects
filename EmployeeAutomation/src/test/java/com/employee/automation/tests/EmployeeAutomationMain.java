package com.employee.automation.tests;

import org.openqa.selenium.WebDriver;
import com.employee.automation.base.DriverSetup;
import com.employee.automation.pages.DashboardPage;
import com.employee.automation.pages.EmployeeDetailsPage;
import com.employee.automation.pages.EmployeeValidationPage;
import com.employee.automation.pages.LoginPage;
import com.employee.automation.pages.LogoutPage;
import com.employee.automation.pages.PIMPage;
import com.employee.automation.utils.ConfigReader;
import com.employee.automation.utils.ExcelUtils;
import com.employee.automation.utils.WaitUtil;

public class EmployeeAutomationMain {

	/*
	 * Entry point class for executing the end-to-end Employee automation workflow.
	 * Reads employee data from Excel, performs login, validation, creation, editing, and logout.
	 * Executes the same steps for both Chrome and Edge browsers.
	 */
	
    private static String excelPath = "src/test/resources/testdata.xlsx";
    private static String sheetName = "Sheet1"; // EmployeeData

    public static void main(String[] args) {
        WebDriver driver = null;

        // For Chrome browser
        try {
            String firstName = ExcelUtils.getCellData(excelPath, sheetName, 1, 0);
            String middleName = ExcelUtils.getCellData(excelPath, sheetName, 1, 1);
            String lastName = ExcelUtils.getCellData(excelPath, sheetName, 1, 2);
            String empUsername = ExcelUtils.getCellData(excelPath, sheetName, 1, 3);
            String empPassword = ExcelUtils.getCellData(excelPath, sheetName, 1, 4);
            String empConfirmPassword = ExcelUtils.getCellData(excelPath, sheetName, 1, 4);
            // String dob = ExcelUtils.getCellData(excelPath, sheetName, 1, 5);
            String nationality = ExcelUtils.getCellData(excelPath, sheetName, 1, 6);
            String gender = ExcelUtils.getCellData(excelPath, sheetName, 1, 7);
            String maritalStatus = ExcelUtils.getCellData(excelPath, sheetName, 1, 8);
            String fullName = firstName + " " + middleName + " " + lastName;

            driver = DriverSetup.getDriver(ConfigReader.getProperty("browser"));
            driver.manage().window().maximize();

            LoginPage loginPage = new LoginPage(driver);
            loginPage.openLoginPage();
            loginPage.loginToApp(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

            DashboardPage dashboard = new DashboardPage(driver);
            dashboard.goToEmployeeListPage();

            EmployeeValidationPage employeeValidator = new EmployeeValidationPage(driver);
            employeeValidator.deleteIfEmployeeExists(fullName);

            dashboard.goToAddEmployeePage();

            PIMPage pimPage = new PIMPage(driver);
            pimPage.enterEmployeeName(firstName, middleName, lastName);
            pimPage.clickCreateLoginDetails();
            pimPage.enterLoginDetails(empUsername, empPassword, empConfirmPassword);
            pimPage.clickSave();

            EmployeeDetailsPage empDetailsPage = new EmployeeDetailsPage(driver);

            // empDetailsPage.setDateOfBirth(dob);
            empDetailsPage.selectNationality(nationality);
            empDetailsPage.selectGender(gender);
            empDetailsPage.selectMaritalStatus(maritalStatus);
            empDetailsPage.clickSave();

            System.out.println("Employee details added and edited successfully.");

            LogoutPage logoutPage = new LogoutPage(driver);
            logoutPage.logout();
            System.out.println("Test completed successfully");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (driver != null) {
                WaitUtil.applyImplicitWait(driver, 5);
                DriverSetup.quitDriver(driver);
            }
        }

        // For Edge browser
        try {
            String firstName = ExcelUtils.getCellData(excelPath, sheetName, 1, 0);
            String middleName = ExcelUtils.getCellData(excelPath, sheetName, 1, 1);
            String lastName = ExcelUtils.getCellData(excelPath, sheetName, 1, 2);
            String empUsername = ExcelUtils.getCellData(excelPath, sheetName, 1, 3);
            String empPassword = ExcelUtils.getCellData(excelPath, sheetName, 1, 4);
            String empConfirmPassword = ExcelUtils.getCellData(excelPath, sheetName, 1, 4);
            // String dob = ExcelUtils.getCellData(excelPath, sheetName, 1, 5);
            String nationality = ExcelUtils.getCellData(excelPath, sheetName, 1, 6);
            String gender = ExcelUtils.getCellData(excelPath, sheetName, 1, 7);
            String maritalStatus = ExcelUtils.getCellData(excelPath, sheetName, 1, 8);
            String fullName = firstName + " " + middleName + " " + lastName;

            driver = DriverSetup.getDriver(ConfigReader.getProperty("alternateBrowser"));
            driver.manage().window().maximize();

            LoginPage loginPage = new LoginPage(driver);
            loginPage.openLoginPage();
            loginPage.loginToApp(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

            DashboardPage dashboard = new DashboardPage(driver);
            dashboard.goToEmployeeListPage();

            EmployeeValidationPage employeeValidator = new EmployeeValidationPage(driver);
            employeeValidator.deleteIfEmployeeExists(fullName);

            dashboard.goToAddEmployeePage();

            PIMPage pimPage = new PIMPage(driver);
            pimPage.enterEmployeeName(firstName, middleName, lastName);
            pimPage.clickCreateLoginDetails();
            pimPage.enterLoginDetails(empUsername, empPassword, empConfirmPassword);
            pimPage.clickSave();

            EmployeeDetailsPage empDetailsPage = new EmployeeDetailsPage(driver);

            // empDetailsPage.setDateOfBirth(dob);
            empDetailsPage.selectNationality(nationality);
            empDetailsPage.selectGender(gender);
            empDetailsPage.selectMaritalStatus(maritalStatus);
            empDetailsPage.clickSave();

            System.out.println("Employee details added and edited successfully.");

            LogoutPage logoutPage = new LogoutPage(driver);
            logoutPage.logout();
            System.out.println("Test completed successfully");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (driver != null) {
                WaitUtil.applyImplicitWait(driver, 5);
                DriverSetup.quitDriver(driver);
            }
        }
    }
}
