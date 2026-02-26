package practiceTask;

import org.openqa.selenium.chrome.ChromeDriver;

public class practiceTwo {
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
		String currentUrl = driver.getCurrentUrl();
		System.out.println("Url = "+ currentUrl);
		if(currentUrl.equals("www.amazon")) {
			System.out.println("Matched");
		}else {
			System.out.println("Not matched");
			System.out.println("Testcase failed");
		}
	}

}
