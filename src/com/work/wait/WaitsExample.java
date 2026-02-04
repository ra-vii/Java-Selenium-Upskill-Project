package com.work.wait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitsExample {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C://selenium/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); 		//implicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));		//explicit wait
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		String[] itemNeeded = { "Brocolli", "Cucumber", "Beetroot", "Carrot" };
		addItems(driver, itemNeeded);
		
		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class='promoCode']")));
		driver.findElement(By.xpath("//input[@class='promoCode']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.className("promoBtn")).click();
		
	
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".promoInfo")));
		System.out.println(driver.findElement(By.cssSelector(".promoInfo")).getText());
	}

	public static void addItems(WebDriver driver, String[] itemNeeded) throws InterruptedException {
		int j = 0;
		List<WebElement> elements = driver.findElements(By.cssSelector("h4.product-name"));
		List<String> itemNeededList = Arrays.asList(itemNeeded);
		for (int i = 0; i < elements.size(); i++) {
			// System.out.println(elements.get(i).getText());
			String[] name = elements.get(i).getText().split(" -");
			if (itemNeededList.contains(name[0].trim())) {
				System.out.println(name[0].trim());
				j++;
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				if (j == itemNeeded.length) {
					break;
				}

			}
		}

	}

}
