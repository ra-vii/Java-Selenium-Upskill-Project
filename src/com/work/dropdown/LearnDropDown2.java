package com.work.dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnDropDown2 {
	
	
	public static void main (String args[]) throws InterruptedException {
		
		System.setProperty("webdriver.edge.driver", "C://selenium/msedgedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(Duration.ofSeconds(2));
		
		for(int i =1 ; i<5; i++)
			driver.findElement(By.id("hrefIncAdt")).click();
		driver.findElement(By.id("btnclosepaxoption")).click();
	}

}
