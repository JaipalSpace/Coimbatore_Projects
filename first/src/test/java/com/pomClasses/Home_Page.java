package com.pomClasses;

import org.openqa.selenium.By;

import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

public class Home_Page {
	
	

	WebDriver driver;

	By logOut = By.xpath("//button[contains(text(),'Log out')]");

	public Home_Page(WebDriver driver) {

		this.driver = driver;

	}

	public void clickOnLogout() {

		driver.findElement(logOut).click();

	}

	public void scrolltoElementView() {

		WebElement element = driver.findElement(logOut);

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true);", element);

	}

}
class LogIn_Page {

	WebDriver driver;

	public LogIn_Page(WebDriver driver) {

		this.driver = driver;

	}

	By usrName = By.id("userName");

	By pwd = By.id("password");

	By loginBtn = By.id("login");

	public void scrolltoElementView() {

		WebElement element = driver.findElement(loginBtn);

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true);", element);

	}

	public void enterUserName(String arg1) {

		driver.findElement(usrName).sendKeys(arg1);

	}

	public void enterPassword(String arg1) {

		driver.findElement(pwd).sendKeys(arg1);

	}

	public void clickOnLogin() {

		driver.findElement(loginBtn).click();

	}

}