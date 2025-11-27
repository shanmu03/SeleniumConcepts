package common;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class SeleniumGenerics {


	public WebDriver openBrowser(String browser , String url)
	{
		WebDriver driver = null;
		if (browser.equalsIgnoreCase("Chrome"))
		{
			//System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("Edge")) 
		{
			System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
			driver = new EdgeDriver();
		}else
		{
			System.out.println("Please use Chrome or Edge browser");
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get(url);
		return driver;

	}

}
