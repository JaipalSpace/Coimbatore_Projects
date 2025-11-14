package com.first;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class AutoSuggestionDemoBB {
	public static void main(String[] args) {
		
		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.bigbasket.com/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		WebElement searchbox = driver.findElement(
				By.xpath("//div[contains(@class,'QuickSearch2')]//child::div[contains(@class,'MenuButton')]/input"));

		searchbox.sendKeys("apple");

		List<WebElement> applesugg = driver
				.findElements(By.xpath("//div[contains(@class,'scale-y-100')]//ul/li//a/span[2]"));

		System.out.println("The total number of Suggested options : " + applesugg.size());

		for (WebElement asg : applesugg) {

			System.out.println(asg.getText());

		}

	}

}