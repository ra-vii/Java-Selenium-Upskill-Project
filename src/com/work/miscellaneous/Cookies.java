package com.work.miscellaneous;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cookies {

	
	public static void main(String[] args) {
		
		System.setProperty("", "");
		WebDriver driver = new ChromeDriver();
		
		//to delete all the cookies
		driver.manage().deleteAllCookies();
		//to delete the current session - give the exact key name of session
		driver.manage().deleteCookieNamed("sessionKey");
		
		
	}
}
