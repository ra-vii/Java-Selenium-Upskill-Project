package com.work.assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2 {

	public static void main(String args[]) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C://selenium/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.findElement(By.xpath("(//input[@name='name'])[1]")).sendKeys("Ravi Chouhan");
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("ravichouhan0701@gmail.com");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("Password");
		driver.findElement(By.id("exampleCheck1")).click();
		driver.findElement(By.id("exampleFormControlSelect1")).click();
		Thread.sleep(Duration.ofSeconds(2));
		driver.findElement(By.xpath("//select[@class='form-control']/option[1]")).click();
		driver.findElement(By.xpath("//input[@id='inlineRadio1']")).click();
		driver.findElement(By.xpath("//input[@type='date']")).sendKeys("07-01-1996");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		Thread.sleep(Duration.ofSeconds(2));
		String successMessage = driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']"))
				.getText();
		System.out.println(successMessage);
	}

}
