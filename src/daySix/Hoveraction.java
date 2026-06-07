package daySix;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Hoveraction {
public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
                "D:\\LearnSelenium\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.browserstack.com/");
        
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("scroll(0,600)");
        Thread.sleep(3000);
        
        WebElement appTest=driver.findElement(By.xpath("//h4[text()='App Testing']"));
        
        Actions ac=new Actions(driver);
        
        ac.moveToElement(appTest).perform();
}
}
