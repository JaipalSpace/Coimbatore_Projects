package com.pomClasses;

import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.PageFactory;

public class Home_Page_withPF {

	WebDriver driver;

	@FindBy(xpath = "//button[contains(text(),'Log out')]")

	WebElement logOut;

	public Home_Page_withPF(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);

	}

	public void clickOnLogout() {

		logOut.click();

	}

	public void scrolltoElementView() {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true);", logOut);

	}

}