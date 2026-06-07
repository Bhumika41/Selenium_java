package daySix;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class Simplealert {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\LearnSelenium\\Driver\\chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		driver.get("https://www.selenium.dev/documentation/webdriver/interactions/alerts");
		
		Thread.sleep(3000);
		
		js.executeScript("window.scrollBy(0,300");
		driver.findElement(By.linkText("See an example alert")).click();
		Alert alert =driver.switchTo().alert();
		
		String text=alert.getText();
		System.out.println(text);
		
		Thread.sleep(2000);
		alert.accept();

	}

}
