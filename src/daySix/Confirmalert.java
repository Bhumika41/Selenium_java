package daySix;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class Confirmalert {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\LearnSelenium\\Driver\\chromedriver.exe");

				ChromeDriver driver = new ChromeDriver();

				driver.manage().window().maximize();

				JavascriptExecutor js =(JavascriptExecutor) driver;

				driver.get("https://www.selenium.dev/documentation/webdriver/interactions/alerts/");

				Thread.sleep(2000);

				js.executeScript("window.scrollBy(0,1100)");

				driver.findElement(By.linkText("See a sample confirm")).click();

				Alert alert = driver.switchTo().alert();

				String text = alert.getText();

				System.out.println(text);
				Thread.sleep(2000);
				alert.dismiss();
	}
	

}
