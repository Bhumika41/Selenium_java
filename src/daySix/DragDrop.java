package daySix;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDrop {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\LearnSelenium\\Driver\\chromedriver.exe");

        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.globalsqa.com/demo-site/draganddrop/");

        Thread.sleep(4000);
        driver.switchTo().frame(driver.findElement(By.cssSelector(".demo-frame")));
        Actions act = new Actions(driver);
        WebElement target = driver.findElement(By.id("trash"));
        WebElement img1 = driver.findElement(By.xpath("(//ul[@id='gallery']/li/img)[1]"));
        WebElement img2 = driver.findElement(By.xpath("(//ul[@id='gallery']/li/img)[2]"));
        WebElement img3 = driver.findElement(By.xpath("(//ul[@id='gallery']/li/img)[3]"));
        WebElement img4 = driver.findElement(By.xpath("(//ul[@id='gallery']/li/img)[4]"));
        act.dragAndDrop(img1, target).perform();
        Thread.sleep(2000);

        act.dragAndDrop(img2, target).perform();
        Thread.sleep(2000);

        act.dragAndDrop(img3, target).perform();
        Thread.sleep(2000);

        act.dragAndDrop(img4, target).perform();

        Thread.sleep(3000);

        driver.quit();
	}
}
