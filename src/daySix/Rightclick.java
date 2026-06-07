package daySix;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Rightclick {
	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver",
				 "D:\\LearnSelenium\\Driver\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	        Actions action = new Actions(driver);
	        WebElement link = driver.findElement(By.cssSelector(".context-menu-one"));
	        action.contextClick(link).perform();
	        WebElement element = driver.findElement(By.cssSelector(".context-menu-icon-copy"));
	        element.click();

	}
}
