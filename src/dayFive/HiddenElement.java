package dayFive;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenElement {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","D:\\LearnSelenium\\Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.w3schools.com/howto/howto_custom_select.asp");
		WebElement customDropDown = driver.findElement(By.className("custom-select")); customDropDown.click();

		WebElement option = driver.findElement(By.xpath("//div[@class=\"custom-select\"]//div[text()='Toyota']"));

		JavascriptExecutor js = (JavascriptExecutor) driver; js.executeScript("arguments[0].click();", option);

		System.out.println(customDropDown.getText());
	}

}
