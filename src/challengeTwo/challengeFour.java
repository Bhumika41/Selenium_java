package challengeTwo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class challengeFour {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		WebElement element = driver.findElement(By.xpath("//input[@name='email']"));
		element.sendKeys("98765432");
		WebElement element2 = driver.findElement(By.xpath("//input[@type='password']"));
        element2.sendKeys("12345789");
        
        driver.findElement(By.xpath("//span[text()='Log in']")).click();

	}

}
