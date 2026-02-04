package com.work.assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment7 {

	public static void main(String args[]) {
		
		System.setProperty("webdriver.chrome.driver", "C://selenium/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		System.out.println("The row count is = "+driver.findElements(By.cssSelector("table[name='courses'] tr")).size());
		System.out.println("The column count is = "+driver.findElements(By.xpath("//table[@name='courses']/tbody/tr[1]/th")).size());
		List<WebElement> rowData = driver.findElements(By.xpath("//table[@name='courses']/tbody/tr[3]/td"));
		
		for(WebElement element : rowData) {
			System.out.print(element.getText()+" | ");
		}
	}
}
