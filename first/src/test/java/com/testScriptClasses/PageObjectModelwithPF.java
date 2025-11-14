//package com.testScriptClasses;
//
//import java.time.Duration;
//
//import org.openqa.selenium.WebDriver;
//
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import org.testng.annotations.BeforeSuite;
//
//import org.testng.annotations.Test;
//
//import com.pomClasses.Home_Page;
//
//import com.pomClasses.LogIn_Page;
//
//public class PageObjectModelwithPF {
//
//	WebDriver driver;
//
//	Home_Page objHomePage;
//
//	LogIn_Page objLoginPage;
//
//	@BeforeSuite
//
//	public void setup() {
//
//		driver = new ChromeDriver();
//
//		driver.manage().window().maximize();
//
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//
//		driver.get("https://demoqa.com/login");
//
//	}
//
//// Use page Object library now 
//
//	@Test(priority = 1)
//
//	public void enter_userDetails() {
//
//		objLoginPage = new LogIn_Page(driver);
//
//		objLoginPage.scrolltoElementView();
//
//		objLoginPage.enterUserName("testuser_1");
//
//		objLoginPage.enterPassword("Test@123");
//
//		objLoginPage.clickOnLogin();
//
//		System.out.println(" Login Successfully, now it is the time to Log Off buddy.");
//
//	}
//
//	@Test(priority = 2)
//
//	public void click_logout() {
//
//		objHomePage = new Home_Page(driver);
//
//		objHomePage.scrolltoElementView();
//
//		objHomePage.clickOnLogout();
//
//		System.out.println(" Logged off Successfully");
//
//	}
//
//	@Test(priority = 3)
//
//	public void tearDown() {
//
//		driver.quit();
//
//	}
//
//}