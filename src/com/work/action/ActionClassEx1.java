package com.work.action;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClassEx1 {

	public static void main(String[] args) {

		
		System.setProperty("webdriver.chrome.driver", "C://selenium/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		WebElement accountMenu = driver.findElement(By.id("nav-link-accountList"));
		WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
		
		action.moveToElement(searchBox).click().keyDown(Keys.SHIFT).sendKeys("Hello").doubleClick().build().perform();
        action.moveToElement(accountMenu).contextClick().build().perform();
	}

}
