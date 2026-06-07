package fourthDay;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frame {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","D:\\LearnSelenium\\Driver\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://letcode.in/frame");
	        
	        driver.manage().window().maximize();
	        
	        driver.get("https://letcode.in/frame");
	     
	        driver.switchTo().frame("firstFr");

	        WebElement firstName = driver.findElement(By.name("fname"));
	        firstName.sendKeys("Bhumika");
	        
	        WebElement innerFrame = driver.findElement(By.xpath("//iframe[@src=\"innerframe\"]"));
	        driver.switchTo().frame(innerFrame);

	        
	        WebElement email = driver.findElement(By.name("email"));
	        email.sendKeys("bbhumi@gmail.com");
			
	        driver.switchTo().parentFrame();
	        WebElement lname=driver.findElement(By.name("lname"));
	        lname.sendKeys("M");
	        
	        driver.switchTo().defaultContent();
	        WebElement frameText=driver.findElement(By.xpath("//h1[text()='Frame']"));
	        System.out.print(frameText.getText());

		
			

	}
}
