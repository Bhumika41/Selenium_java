package challengeTwo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class challengeSeven {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        Thread.sleep(3000);        
        WebElement search = driver.findElement(By.xpath("//input[@name='q']"));
		search.sendKeys("Redmi",Keys.ENTER);

	}

}