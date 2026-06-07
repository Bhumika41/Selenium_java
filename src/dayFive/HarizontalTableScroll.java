package dayFive;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class HarizontalTableScroll {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","D:\\LearnSelenium\\Driver\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://datatables.net/examples/basic_init/scroll_x.html");
		JavascriptExecutor js = (JavascriptExecutor) driver;

		Thread.sleep(3000);

		js.executeScript("window.scrollBy (0,900)");
		Thread.sleep(3000);
		js.executeScript("document.querySelector('.dt-scroll-body').scrollLeft=150");
	}

}
