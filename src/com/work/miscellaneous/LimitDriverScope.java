package com.work.miscellaneous;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LimitDriverScope {

	public static void main(String[] args) {

		
		System.setProperty("webdriver,chrome,driver", "C://selenium/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		String clickOnLink = Keys.chord(Keys.CONTROL,Keys.ENTER);
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElements(By.tagName("a")).size());
		
		//scope limiting here with particular section 
		WebElement footerDriver = driver.findElement(By.id("gf-BIG")); 
		System.out.println(footerDriver.findElements(By.tagName("a")).size());
		
		//Limiting the driver to only one column
		WebElement firstColumn = footerDriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		
		int linkCount = firstColumn.findElements(By.tagName("a")).size();
		System.out.println(linkCount);
		
		//Getting all the title of link on first column
		for(int i = 1; i<linkCount; i++) {
			firstColumn.findElements(By.tagName("a")).get(i).sendKeys(clickOnLink);
		}
		
		Set<String> openedWindow = driver.getWindowHandles();
		Iterator<String> it = openedWindow.iterator();
		
		while(it.hasNext()) {
			System.out.println(driver.switchTo().window(it.next()).getTitle());
		}
	
	}
	

}
