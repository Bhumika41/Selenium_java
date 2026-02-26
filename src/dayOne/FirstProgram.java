package dayOne;

import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstProgram {

	public static void main(String[] args) throws InterruptedException {
		//1. System configuration
		System.setProperty("webdriver.chrome.driver", "D:\\LearnSelenium\\Driver\\chromedriver.exe" );
		
		//2.Initializing chromeDriver
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://web.whatsapp.com/");
		Thread.sleep(3000);
		
		String myPageTitle = driver.getTitle();
		System.out.println("Title = "+myPageTitle);
		
		String windowHandle = driver.getWindowHandle();
		System.out.println("ID = "+windowHandle);
		
		String currentUrl = driver.getCurrentUrl();
		System.out.println("URL OF THE PAGE = "+currentUrl);
		
		String pageSource = driver.getPageSource();
		System.out.println("Page Source = "+pageSource);
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://www.google.com");
		Thread.sleep(5000);
		
		}

}
