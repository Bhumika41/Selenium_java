package practiceTask;

import java.time.Duration;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class practiceThree {
    public static void main(String[] args) throws InterruptedException {

        // Disable automation detection
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");

        ChromeDriver driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open Meesho
        driver.get("https://www.meesho.com/");
        Thread.sleep(5000);

        // Navigate to Amazon
        driver.navigate().to("https://www.amazon.com/");
        Thread.sleep(5000);

        // Get Amazon Title
        String title = driver.getTitle();
        System.out.println("Title = " + title);

        // Get Amazon Page Source
        String pageSource = driver.getPageSource();
        System.out.println("Source code = " + pageSource);

  
    }
}