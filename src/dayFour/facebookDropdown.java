package dayFour;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class facebookDropdown {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click Create New Account
        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Create new account")))
                .click();

        // Wait for dropdown to appear
        WebElement monthDropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("month")));

        // Use Select class
        Select select = new Select(monthDropdown);

        // Get all options
        List<WebElement> options = select.getOptions();

        System.out.println("Month Dropdown Options:");

        for (WebElement option : options) {
            System.out.println(option.getText());
        }

        driver.quit();
	}
}
