package com.work.assignment;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment3 {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver,chrome,driver", "C://selenium/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.manage().window().maximize();
		String[] itemsNeeded = { "iphone", "Samsung", "Nokia", "Blackberry" };
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Learning@830$3mK2");
		driver.findElement(By.xpath("//input[@value='user']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("myModal")));
		driver.findElement(By.xpath("//button[@id='okayBtn']")).click();
		
		Select option = new Select(driver.findElement(By.xpath("//select[@class='form-control']")));
		option.selectByVisibleText("Consultant");
		
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("signInBtn")).click();
		
		List<String> itemNeededList = Arrays.asList(itemsNeeded);
		List<WebElement> elements = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("h4.card-title")));
		for (int i = 0; i < elements.size(); i++) {
			String names = elements.get(i).getText();
			String[] name = names.split(" ");
			System.out.println(name[0]);
			if (itemNeededList.contains(name[0])) {
				driver.findElements(By.xpath("//div[@class='card-footer']/button")).get(i).click();
			}
		}
		driver.findElement(By.xpath("//a[@class='nav-link btn btn-primary']")).click();

	}
}
