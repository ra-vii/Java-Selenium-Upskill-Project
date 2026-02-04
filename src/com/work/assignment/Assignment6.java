package com.work.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment6 {

	public static void main(String[] args) {

		
		System.setProperty("webdriver.chrome.driver","C://selenium/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.findElement(By.id("checkBoxOption1")).click();
		String optionName = driver.findElement(By.cssSelector("label[for='bmw']")).getText();
		
		Select dropdown = new Select(driver.findElement(By.id("dropdown-class-example")));
		dropdown.selectByContainsVisibleText(optionName);
		
		driver.findElement(By.id("name")).sendKeys(optionName);
		driver.findElement(By.id("alertbtn")).click();
		String alertText = driver.switchTo().alert().getText();
		
		if(alertText.contains(optionName)) 
			  System.out.println("The correct option reached");
		else
			  System.out.println("Something went wrong");
		
	}

}
