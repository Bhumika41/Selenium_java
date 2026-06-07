package dayFive;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollOperation {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","D:\\LearnSelenium\\Driver\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor) driver;
		driver.get("https://demo.guru99.com/test/guru99home/");
		WebElement iframetext = driver.findElement(By.xpath("//h3[text()='iFrame will not show if you have adBlock extension enabled']"));
	    js.executeScript("arguments[0].scrollIntoView(true);",iframetext);
	}

}
