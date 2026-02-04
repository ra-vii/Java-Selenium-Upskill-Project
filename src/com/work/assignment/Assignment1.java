package com.work.assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Assignment1 {

	public static void main(String args[]) {

		System.setProperty("webdriver.chrome.driver", "C://selenium/chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).isSelected());
		boolean element = driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).isEnabled();
		System.out.println(element);

		driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).click();
		Assert.assertFalse(driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).isSelected());
		boolean element2 = driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).isEnabled();
		System.out.println(element2);

		List<WebElement> count = driver.findElements(By.xpath("//input[@type='checkbox']"));
		System.out.println("The number of checkbox present on the webpage are " + count.size());
	}

}
