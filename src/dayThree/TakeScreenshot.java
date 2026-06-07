package dayThree;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakeScreenshot {
	public static void main(String[] args) throws InterruptedException, IOException {
		
	System.setProperty("webdriver.chrome.driver","D:\\LearnSelenium\\Driver\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	
    Thread.sleep(3000);
    
   //step 1:Create file name for screenshot
    String fname="error002";
    
    //step 2:using takes screenshot method
   TakesScreenshot ts = (TakesScreenshot) driver;
   
   //store the screenshot in temporary file
   File temp = driver.findElement(By.xpath("//input[@name='email']")).getScreenshotAs(OutputType.FILE);   
   //mention the source folder to save the screenshot
   File src = new File("./ErrorShots/"+fname+".png");
   FileHandler.copy(temp, src);
   
} 
}