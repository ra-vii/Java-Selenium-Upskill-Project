package com.work.basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class LocatorExTwo {

	public static void main(String[] args) throws InterruptedException {


		System.setProperty("webdriver.chrome.diver", "C://selenium/msedgedriver.exe");
		WebDriver driver= new EdgeDriver(); 
		String name = "ravichouhan0701@gmail.com";
		String password = getPassword(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice");
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys(name);
		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys(password);
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
		Thread.sleep(Duration.ofSeconds(2));
		Assert.assertEquals(driver.findElement(By.tagName("p")).getText(),"You are successfully logged in.");
		Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(),"Hello "+name+",");
		driver.findElement(By.xpath("//button[text()='Log Out']")).click();
		driver.close();
	}
	
	public static String getPassword(WebDriver driver) {
		
		
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		driver.findElement(By.cssSelector("input[placeholder='Name']")).sendKeys("Ravi");
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("ravichouhan0701@gmail.com");
		driver.findElement(By.cssSelector("input[placeholder='Phone Number']")).sendKeys("123455767");
		driver.findElement(By.xpath("//button[@class='reset-pwd-btn']")).click();
		String text = driver.findElement(By.cssSelector("p[class='infoMsg']")).getText();
		String [] pass1 = text.split("'");
		String pass2[] = pass1[1].split("'");
		String password = pass2[0];
		
		
		
		
		return password;
	}

}
