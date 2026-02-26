package searchContext;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dayTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","D:\\LearnSelenium\\Driver\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		WebElement element = driver.findElement(By.xpath("//input[@name='email']"));
		element.sendKeys("98765432");
		
	/*	WebElement element2 = driver.findElement(By.id("_R_1hmkqsqppb6amH1_")); //span[text()='Log in']
        element2.sendKeys("123456789");*/
		WebElement element2 = driver.findElement(By.xpath("//input[@type='password']"));
        element2.sendKeys("12345789");
        
        driver.findElement(By.xpath("//span[text()='Log in']")).click();
//        driver.findElement(By.xpath("//span[text()='Forgotten password?']")).click();
        driver.findElement(By.xpath("//span[text()='Create new account']")).click();
        }

}
