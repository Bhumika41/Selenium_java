package daySix;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Doubleclick {
	public static void main(String[] args) {
			System.setProperty("webdriver.chrome.driver",
					"D:\\LearnSelenium\\Driver\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://www.facebook.com/");

	        WebElement email=driver.findElement(By.xpath("//input[@name='email']"));
	        email.sendKeys("Bhumi");
	        
	        Actions actions=new Actions(driver);
	        actions.doubleClick(email).perform();
	}
}
