package com.work.miscellaneous;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableGridEx {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C://selenium/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		int total = 0;
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		List<WebElement>elements = driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		for(WebElement element : elements) {
			total+= Integer.parseInt(element.getText());
		}
		
		int expectedTotal =  Integer.parseInt(driver.findElement(By.className("totalAmount")).getText().split(":")[1].trim());
		
		if(total==expectedTotal) 
			System.out.println("Total is correct");
		else
			System.out.println("Total is incorrect");
		
	}

}
