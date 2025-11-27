package day6;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles {

	public WebDriver driver = null;

	public void openBrowser()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://leafground.com/window.xhtml");
	}

	public void switchTOChildWindow()
	{
	String parentWindowSessionID = driver.getWindowHandle();
	System.out.println("ParentSession ID : " + parentWindowSessionID);
	
		

		WebElement ele= driver.findElement(By.xpath("//span[text()='Open Multiple']"));
		ele.click();

		Set<String>allwinSessionIds = driver.getWindowHandles();
		System.out.println("allwinSessionIds :" + allwinSessionIds);
		for (String sessionId : allwinSessionIds) 
		{
			if (!sessionId.equals(parentWindowSessionID))
			{
				driver.switchTo().window(sessionId);
				if (driver.getTitle().contains("Web Table"));
				{
					WebElement Ele = driver.findElement(By.xpath("//span[text()='Customer Analytics Table']"));
					Ele.getText();
					break;
				}
			}

		}

	}
	public static void main(String[] args)
	{
		WindowHandles obj = new WindowHandles();
		obj.openBrowser();
		obj.switchTOChildWindow();
	}
}


