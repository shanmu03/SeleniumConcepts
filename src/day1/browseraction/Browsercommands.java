package day1.browseraction;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browsercommands {
	
	// Interface - Abstract Methods and Static Constants
	// Class  -  Variables , Methods and Constructor

	public void openBrowser() throws InterruptedException {
	
		System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
      	WebDriver driver = new ChromeDriver();
//		WebDriverManager.chromedriver().setup();
//		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.manage().window().minimize();
		//driver.manage().window().fullscreen();
		driver.get ("https://bsparksoftwaretechnologies.com//");
		driver.navigate().back();
		Thread.sleep(3000);
		driver.navigate().forward();
		Thread.sleep(3000);
		driver.navigate().refresh();
		Thread.sleep(3000);
		String pageTitle = driver.getTitle();
		System.out.println("The Page title is "+ pageTitle);

		String currentURL = driver.getCurrentUrl();
		System.out.println(currentURL);

		String actualSrc =driver.getPageSource();
		System.out.println(actualSrc);

		//driver.close();
	}

	public static void main(String[] args) throws InterruptedException  {

		Browsercommands obj = new Browsercommands();
		obj.openBrowser();

	}

}
