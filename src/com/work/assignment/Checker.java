package com.work.assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Checker {

	public static void main(String args[]) throws InterruptedException {      WebDriver driver = new ChromeDriver();

    driver.manage().window().maximize();

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    driver.get("https://rahulshettyacademy.com/loginpagePractise/");

driver.findElement(By.id("username")) .sendKeys("rahulshettyacademy");

    driver.findElement(By.id("password")) .sendKeys("Learning@830$3mK2");

driver.findElement(By.cssSelector("input[value='user']")).click();

    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));

    driver.findElement(By.id("okayBtn")).click();

    WebElement dropdown = driver.findElement(By.cssSelector("select.form-control"));

    Select select = new Select(dropdown);

    select.selectByVisibleText("Consultant");

driver.findElement(By.id("terms")).click();

    driver.findElement(By.id("signInBtn")).click();

wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h4.card-title")));

List<WebElement> addButtons =

            driver.findElements(By.cssSelector(".card-footer button"));

    for (WebElement button : addButtons) {

        button.click();

    }

    driver.findElement(By.cssSelector("a.nav-link.btn.btn-primary")).click();



    System.out.println("All products added and Checkout clicked successfully");

}}

