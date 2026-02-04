package com.work.basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class SelIntroduction {
	
	public static void main( String args[]) {
		
		 //WebDriver driver = new ChromeDriver(); // Selenium Manager handles driver
		
		System.setProperty("webdriver.edge.driver", "C://selenium/msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
	        driver.get("https://rahulshettyacademy.com/");
	        
	        System.out.println(driver.getTitle());
	        System.out.println(driver.getCurrentUrl());
	        
	        driver.close();
	        
	}

}
