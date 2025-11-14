package com.pomClasses;

import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.PageFactory;

public class LogIn_Page_withPF {

	WebDriver driver;

	public LogIn_Page_withPF(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);

	}

	@FindBy(id = "userName")

	WebElement usrName;

	@FindBy(id = "password")

	WebElement pwd;

	@FindBy(id = "login")

	WebElement loginBtn;

	public void scrolltoElementView() {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true);", loginBtn);

	}

	public void enterUserName(String arg1) {

		usrName.sendKeys(arg1);

	}

	public void enterPassword(String arg1) {

		pwd.sendKeys(arg1);

	}

	public void clickOnLogin() {

		loginBtn.click();

	}

}