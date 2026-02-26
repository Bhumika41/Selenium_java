package challengeTwo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class challengeOne {
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver","D:\\LearnSelenium\\Driver\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");

//	WebElement element = driver.findElement(By.id("_R_1h6kqsqppb6amH1_"));
//	element.sendKeys("98765432");
	
	WebElement element = driver.findElement(By.name("email"));
	element.sendKeys("98765432");
	
	WebElement element2 = driver.findElement(By.id("_R_1hmkqsqppb6amH1_"));
	element2.sendKeys("378474y82");
	
	WebElement pathlogin = driver.findElement(By.xpath("//span[text()='Log in']"));
	pathlogin.click();
	
}
}
