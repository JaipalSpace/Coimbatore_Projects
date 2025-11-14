package com.test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class SelectDropDown {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.policybazaar.com/");
		driver.manage().window().maximize();
		
//		driver.findElement(By.xpath("//*[@id=\"super-container\"]/div/div[1]/header/div[2]/div/div/div/div[1]/div/a[5]")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement sportsTab = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("/html/body/main/div[2]/section/div[7]/a/div[1]/p")
		));
		sportsTab.click();
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement germany = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//*[@id=\"favourite-country\"]/li[4]/p")
		));
		germany.click();

//		WebElement drpCountryEle=driver.findElement(By.xpath("//select[@id='country']"));
//		Select drpCountry=new Select(drpCountryEle);
		
		//select option from the drop down
		
		//drpCountry.selectByVisibleText("France");
		//drpCountry.selectByValue("japan");
		//drpCountry.selectByIndex(2);
		
		//capture the options from the dropdown
		
//		List<WebElement>options=drpCountry.getOptions();
//		System.out.println("Number of options in a drop down:"+options.size()); //10
		
		//printing the options
		/*for(int i=0;i<options.size();i++)
		{
			System.out.println(options.get(i).getText());
			
		}
		*/
		
//		//enhanced for loop
//		for(WebElement op:options)
//		{
//			System.out.println(op.getText());
//			
//		}
		
		
	}

}









