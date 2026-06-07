package dayFive;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","D:\\LearnSelenium\\Driver\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		//Vertical Scroll

		driver.get("https://practice.expandtesting.com/scrollbars");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(3000);
		js.executeScript("window.scrollBy (0,200)");
		Thread.sleep(3000);
		 WebElement scrollBox = driver.findElement(By.xpath("//div[contains(@style,'overflow-y')]"));

	        // Scroll inside the box vertically
	        js.executeScript("arguments[0].scrollTop=150", scrollBox);

	        Thread.sleep(2000);
	        js.executeScript("arguments[0].scrollLeft=200", scrollBox);
	        Thread.sleep(3000);

	        // Locate the Hiding Button
	        WebElement hidingButton = driver.findElement(By.xpath("//button[text()='Hiding Button']"));

	        // Click the button
	        hidingButton.click();



	}
}
