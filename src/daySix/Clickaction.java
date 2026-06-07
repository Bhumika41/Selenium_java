package daySix;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Clickaction {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\LearnSelenium\\Driver\\chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.browserstack.com/");
		
		Actions action=new Actions(driver);
		WebElement element = driver.findElement(By.xpath("//a[text()='Get started free']"));
		
		Thread.sleep(2000);
		action.moveToElement(element).click().perform();
	}

}
