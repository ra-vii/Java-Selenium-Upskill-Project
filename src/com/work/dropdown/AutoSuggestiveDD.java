package com.work.dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class AutoSuggestiveDD {

	
	public static void main(String args[]) throws InterruptedException {
		
		System.setProperty("webdriver.edge.driver", "C://selenium/msedgedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("autosuggest")).sendKeys("ind");
		Thread.sleep(Duration.ofSeconds(2));
		
		List<WebElement> elements = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		for(WebElement element : elements) {
			if(element.getText().equalsIgnoreCase("India")) {
				element.click();
				break;
				}
			
		}
		
	}
}
