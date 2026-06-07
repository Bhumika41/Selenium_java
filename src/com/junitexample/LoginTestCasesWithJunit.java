package com.junitexample;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTestCasesWithJunit {
	WebDriver driver;

	// Runs before every test case
	 @BeforeAll
	    static void startTest() {
	        System.out.println("____ Test Execution Started _____");
	        System.setProperty("webdriver.chrome.driver", 
	        		"D:\\LearnSelenium\\Driver\\chromedriver.exe");
	    }

	    // Runs before each test
	    @BeforeEach
	    public void setup() {

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://practicetestautomation.com/practice-test-login/");
	    }

	    // TC_01 Valid Login
	    @Test
	    public void validLoginTest() throws InterruptedException {

	        driver.findElement(By.id("username")).sendKeys("student");
	        driver.findElement(By.id("password")).sendKeys("Password123");
	        driver.findElement(By.id("submit")).click();

	        Thread.sleep(2000);

	        if (driver.getCurrentUrl().contains("logged-in-successfully")) {
	            System.out.println("TC_01 Passed - Valid Login Successful");
	        } else {
	            System.out.println("TC_01 Failed");
	        }
	    }

	    // TC_02 Invalid Password
	    @Test
	    public void invalidPasswordTest() throws InterruptedException {

	        driver.findElement(By.id("username")).sendKeys("student");
	        driver.findElement(By.id("password")).sendKeys("Password12");
	        driver.findElement(By.id("submit")).click();

	        Thread.sleep(2000);

	        if (driver.getPageSource().contains("Your password is invalid")) {
	            System.out.println("TC_02 Passed - Invalid Password Error Displayed");
	        } else {
	            System.out.println("TC_02 Failed");
	        }}


//        assertTrue(driver.getPageSource().contains("Your password is invalid"),
//        "TC_02 Failed - Invalid Password Error not displayed");
//
//        System.out.println("TC_02 Passed - Invalid Password Error Displayed");
//	    }

	    // TC_03 Invalid Username (Skipped)
	    @Disabled("Skipping this test")
	    @Test
	    public void invalidUsernameTest() throws InterruptedException {

	        driver.findElement(By.id("username")).sendKeys("wronguser");
	        driver.findElement(By.id("password")).sendKeys("Password123");
	        driver.findElement(By.id("submit")).click();

	        Thread.sleep(2000);

	        if (driver.getPageSource().contains("Your username is invalid")) {
	            System.out.println("TC_03 Passed - Invalid Username Error Displayed");
	        } else {
	            System.out.println("TC_03 Failed");
	        }
	    }

	    // TC_04 Both Invalid Credentials
	    @Test
	    public void bothInvalidTest() throws InterruptedException {

	        driver.findElement(By.id("username")).sendKeys("wronguser");
	        driver.findElement(By.id("password")).sendKeys("wrongpass");
	        driver.findElement(By.id("submit")).click();

	        Thread.sleep(2000);

	        if (driver.getPageSource().contains("invalid")) {
	            System.out.println("TC_04 Passed - Login Failed as Expected");
	        } else {
	            System.out.println("TC_04 Failed");
	        }
	       
	    }

	    // Runs after each test
	    @AfterEach
	    public void closeBrowser() {
	        driver.quit();
	    }

	    // Runs once after all tests
	    @AfterAll
	    static void endTest() {
	        System.out.println("_____ Test Execution Completed _____");
	    }
	}


//@ParameterizedTest
//@CsvSource({
//    "student, Password123"
//})
//public void validLoginTest(String username, String password) throws InterruptedException {
//
//    driver.findElement(By.id("username")).sendKeys(username);
//    driver.findElement(By.id("password")).sendKeys(password);
//    driver.findElement(By.id("submit")).click();
//
//    Thread.sleep(2000);
//
//    if (driver.getCurrentUrl().contains("logged-in-successfully")) {
//        System.out.println("TC_01 Passed - Valid Login Successful");
//    } else {
//        System.out.println("TC_01 Failed");
//    }
//}
