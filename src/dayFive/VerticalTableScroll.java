package dayFive;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerticalTableScroll {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","D:\\LearnSelenium\\Driver\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		//Vertical Scroll

		driver.get("https://getdataden.com/docs/grid/layout/custom-css/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(3000);
		js.executeScript("window.scrollBy (0,300)");

		//scroll table vertically

		Thread.sleep(3000);

		js.executeScript("document.querySelector('.data-den-grid-main').scrollTop=158");
	}

}
