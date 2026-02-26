package practiceTask;

import org.openqa.selenium.chrome.ChromeDriver;

public class practiceOne {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","D:\\LearnSelenium\\Driver\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String title = driver.getTitle();
		System.out.println("Tiltle = "+title);			
		String windowHandle = driver.getWindowHandle();
		System.out.println("ID = "+ windowHandle);
		if(title.equals("Facebook")) {
			System.out.println("Title Matched");
		}
	}

}
