package practiceTask;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class practiceThree {

    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        ChromeDriver driver = new ChromeDriver(options);
        driver.get("https://www.meesho.com/");
        Thread.sleep(5000);
        driver.navigate().to("https://www.amazon.com");
        Thread.sleep(3000);
        String title = driver.getTitle();
        System.out.println("Amazon Title: " + title);
        driver.navigate().back();
        Thread.sleep(2000);
        System.out.println("Moved Back To: " + driver.getTitle());
        driver.navigate().forward();
        Thread.sleep(2000);
        System.out.println("Moved Forward To: " + driver.getTitle());

        String expectedTitle = "Amazon";
        String actualTitle = driver.getTitle();

        if (actualTitle.contains(expectedTitle)) {
            System.out.println("Test Case Passed - Title Matched");
        } else {
            System.out.println("Test Case Failed - Title Not Matched");
        }

        driver.quit();
    }
}