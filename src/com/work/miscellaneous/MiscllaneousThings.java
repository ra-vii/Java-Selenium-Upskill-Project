package com.work.miscellaneous;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MiscllaneousThings {

	public static void main(String[] args) {

		//to add extensions 
		ChromeOptions options = new ChromeOptions();
		options.addExtensions(new File("/path/to/extension.crx"));

		//to use proxy
		// Add the WebDriver proxy capability.
		Proxy proxy = new Proxy();
		proxy.setHttpProxy("myhttpproxy:3337");
		options.setCapability("proxy", proxy);

		//to already open the browser in maximize mode
		options.addArguments("start-maximized");
		
		//to block the pop-up windows
		options.setExperimentalOption("excludeSwitches",Arrays.asList("disable-popup-blocking"));
		
		//to set the downloading path
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("download.default_directory", "/directory/path");
		options.setExperimentalOption("prefs", prefs);
		
		ChromeDriver driver = new ChromeDriver(options);
		
		driver.get(null);
		
	}

}
