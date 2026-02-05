package com.work.miscellaneous;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;


public class BrokenLinks {

	public static void main(String agrs[]) throws MalformedURLException, IOException, URISyntaxException {
		
		
		System.setProperty("webdriver.chrome.driver", "C://selenium/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		SoftAssert assertCheck = new SoftAssert();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		//driver.findElement(By.cssSelector("a[href*='brokenlink']")).click();
		
		List<WebElement> linksToCheck = driver.findElements(By.cssSelector("div[id='gf-BIG'] a"));
		
		for(WebElement element : linksToCheck) {
			
			String url = element.getAttribute("href");
			HttpURLConnection connection = (HttpURLConnection)new URI(url).toURL().openConnection();
			connection.setRequestMethod("HEAD");
			connection.connect();
			int responseCode = connection.getResponseCode();
			
			assertCheck.assertTrue(responseCode<400, "The link of "+element.getText()+" is failed with statuscode - "+responseCode);
			
			/*
			 * if(responseCode<400) {
			 * System.out.println("the link of "+element.getText()+" is working fine "
			 * +responseCode); } else { System.out.println("the link of "+element.getText()
			 * +" is broken-----------------------Error "+responseCode); }
			 */
			
				
		}
		assertCheck.assertAll();
		
		
	}
}
