package day1.browseraction;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowserHW {

public void browserOpen(){
		System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get ("https://playground.intellectsoftwareacademy.com/");
}
	public void refresh(){
		System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get ("https://playground.intellectsoftwareacademy.com/");
		driver.navigate().refresh();
	}
public void back(){
		System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get ("https://playground.intellectsoftwareacademy.com/");
		driver.get("https://www.mercedes-benz.co.in/passengercars/models/suv/gle/overview.html");
		driver.navigate().back();
	}
	public void minimize(){
		System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get ("https://playground.intellectsoftwareacademy.com/");
		driver.manage().window().minimize(); }
		
		public void close ()
		{
			System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.get ("https://playground.intellectsoftwareacademy.com/");
			driver.close();

		}
		public void getTitle ()
		{
			System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.get ("https://playground.intellectsoftwareacademy.com/");
			String Title = driver.getTitle();
			System.out.println("The Title is "+ Title);
			driver.manage().window().maximize();
			driver.navigate().refresh();
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement element = wait.until(ExpectedConditions.


		}

		public void geturl ()
		{
			System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.get ("https://playground.intellectsoftwareacademy.com/");
			String url = driver.getCurrentUrl();
			System.out.println(url);
			
		}
		
		public void getsrc ()
		{
			System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.get ("https://playground.intellectsoftwareacademy.com/");
			String getsource = driver.getPageSource();
			System.out.println(getsource);
			driver.manage().window().maximize();
			driver.navigate().refresh();
		}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OpenBrowserHW obj = new OpenBrowserHW();
		obj.browserOpen();
		obj.refresh();
		obj.back();
		obj.minimize();
		obj.close();
		obj.getTitle();
		obj.geturl();
		obj.getsrc();
		

	}

}
