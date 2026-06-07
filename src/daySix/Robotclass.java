package daySix;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Robotclass {
	public static void main(String[] args) throws AWTException, InterruptedException {
		System.setProperty(null, null);
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.facebook.com/");
	        WebElement email = driver.findElement(By.name("email"));
	        email.sendKeys("Bhumi");
	        Actions actions = new Actions(driver);
	        actions.doubleClick(email).perform();
	        Robot r = new Robot();
	        r.keyPress(KeyEvent.VK_CONTROL);
	        r.keyPress(KeyEvent.VK_C);

	        r.keyRelease(KeyEvent.VK_CONTROL);
	        r.keyRelease(KeyEvent.VK_C);

	        Thread.sleep(1000);

	        r.keyPress(KeyEvent.VK_TAB);
	        r.keyRelease(KeyEvent.VK_TAB);

	        r.keyPress(KeyEvent.VK_CONTROL);
	        r.keyPress(KeyEvent.VK_V);

	        r.keyRelease(KeyEvent.VK_CONTROL);
	        r.keyRelease(KeyEvent.VK_V);
	}
}
