package com.work.calendar;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;


public class CalenderExample {


	public static void main(String args[]) throws InterruptedException { 
	
		System.setProperty("webdriver.chrome.driver","C://selenium/chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		
		String month = "8";
		String date = "7";
		String year = "2027";
		String [] checkList= {month,date,year};

		driver.findElement(By.className("react-date-picker__inputGroup")).click();
		driver.findElement(By.className("react-calendar__navigation__label")).click();
		driver.findElement(By.className("react-calendar__navigation__label")).click();
		driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
		driver.findElement(By.cssSelector("div[class*='year-view__months'] button:nth-child("+month+")")).click();
		driver.findElement(By.xpath("//abbr[text()='"+date+"']")).click();
		
		List<WebElement> actualList = driver.findElements(By.cssSelector(".react-date-picker__inputGroup__input"));
		
		for(int i =0; i<actualList.size(); i++) {
			String value =actualList.get(i).getAttribute("value");
			System.out.println(value);
			Assert.assertEquals(value, checkList[i]);
		}
		driver.close();
	}
}
