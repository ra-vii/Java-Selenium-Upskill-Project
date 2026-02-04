package com.work.dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class CompleteTestClickJet {
	
	public static void main( String args[]) throws InterruptedException {
		
		
		System.setProperty("webdriver.chrome.driver", "C://selenium/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("autosuggest")).sendKeys("Ind");
		Thread.sleep(Duration.ofSeconds(2));
		driver.findElement(By.xpath("//a[@id='ui-id-4']")).click();
		
		if(!driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).isEnabled()) {
			driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).click();
		}
		Thread.sleep(Duration.ofSeconds(2));
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value='BHO']")).click();
		Thread.sleep(Duration.ofSeconds(2));
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='GOI']")).click();
		driver.findElement(By.xpath("//a[@class='ui-state-default ui-state-active']")).click();
		driver.findElement(By.xpath("//div[@id='Div1']//button[@class='ui-datepicker-trigger']")).click();
		driver.findElement(By.xpath("//a[@class='ui-state-default ui-state-active']")).click();
		driver.findElement(By.xpath("//div[@id='divpaxinfo']")).click();
		Thread.sleep(Duration.ofSeconds(2));
		for(int i=0; i<5; i++)
		driver.findElement(By.xpath("//span[@id='hrefIncAdt']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//span[@id='spanAudlt']")).getText(), "6");
		driver.findElement(By.cssSelector("input[id*='chk_SeniorCitizenDiscount']")).click();
		driver.findElement(By.xpath("//input[@name='ctl00$mainContent$btn_FindFlights']")).click();
		
		
		
		
		
	}

}
