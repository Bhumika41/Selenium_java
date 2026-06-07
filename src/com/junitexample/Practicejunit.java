package com.junitexample;


import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class Practicejunit {

    WebDriver driver;
    
    @BeforeAll
    static void startTest() {
        System.out.println("____ Test Execution Started _____");
        System.setProperty("webdriver.chrome.driver", 
        		"D:\\LearnSelenium\\Driver\\chromedriver.exe");
    }

    @BeforeEach
    void setUp() throws InterruptedException {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://practicetestautomation.com/practice-test-table/");
    }
    
    @Test
    void filterLanguageJava() {

        driver.findElement(By.xpath("//input[@value='Java']")).click();

        boolean status = driver.getPageSource().contains("Java");

        assertTrue(status, "TC01 Failed - Java filter not working");

        if(status)
            System.out.println("TC01 Passed - Java filter working");
        else
            System.out.println("TC01 Failed");
    }
    
    
    
        @AfterEach
	    public void closeBrowser() {
	        driver.quit();
	    }

	    @AfterAll
	    static void endTest() {
	        System.out.println("_____ Test Execution Completed _____");
    }
}