package assessment;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automation {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver","D:\\LearnSelenium\\Driver\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://demoqa.com/automation-practice-form");
	driver.manage().window().maximize();
	Thread.sleep(3000);
	driver.findElement(By.id("firstName")).sendKeys("Bhumika");
    driver.findElement(By.id("lastName")).sendKeys("");
    driver.findElement(By.id("userEmail")).sendKeys("bbhumi@gmail.com");
    driver.findElement(By.xpath("//label[text()='Female']")).click();
    driver.findElement(By.id("userNumber")).sendKeys("9876543210");

    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("window.scrollBy(0,500)");

    Thread.sleep(2000);

    driver.findElement(By.id("subjectsInput")).sendKeys("Computer Science");
    Thread.sleep(1000);
    driver.findElement(By.id("subjectsInput")).sendKeys("\n");

    driver.findElement(By.xpath("//label[text()='Sports']")).click();
    driver.findElement(By.xpath("//label[text()='Reading']")).click();
    driver.findElement(By.xpath("//label[text()='Music']")).click();
    driver.findElement(By.id("currentAddress")).sendKeys("Coimbatore");

    driver.findElement(By.id("submit")).click();

    Thread.sleep(3000);
}
}
