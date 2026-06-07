package com.junitexample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTestCases {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				 "D:\\LearnSelenium\\Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String url = "https://practicetestautomation.com/practice-test-login/";
		// TC_01 Valid Login 
		 driver.get(url);
         driver.findElement(By.id("username")).sendKeys("student");
		 driver.findElement(By.id("password")).sendKeys("Password123");
		 driver.findElement(By.id("submit")).click();
		 Thread.sleep(2000);
		 if(driver.getCurrentUrl().contains("logged-in-successfully"))
	     { 
			 System.out.println("TC_01 Passed -Valid Login Successful"); } 
		 else {
		 System.out.println("TC_01 Failed"); }
//	     driver.navigate().back();
	}

}
