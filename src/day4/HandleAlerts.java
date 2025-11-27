package day4;

import java.time.Duration;

// Types of alert in Selenium - Simple Alert, Prompt Alert, Confirmation Alert  

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {

	public WebDriver driver = null;

	public void openBrowser()
	{
		//System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://playground.intellectsoftwaretechnologies.com/alert");
	}

	public void acceptAlertBox() throws InterruptedException
	{
		WebElement buttonEle = driver.findElement(By.xpath("//button[@onclick='normalAlert()']"));
		buttonEle.click();

		Alert at =driver.switchTo().alert();
		Thread.sleep(2000);
		String actualValue = at.getText();
		// Get the text from the Alert Box
		System.out.println(actualValue); 

		// String Value --> equals,equalsIgnoreCase or contains
		// Number Value --> == , => , =< ,!=

		if (actualValue.equals("I AM AN ALERT BOX !"))
		{
			at.accept();
			//at.dismiss();   // Cancel 
			//at.sendKeys("Shanmu"); // Type value in Input box
			// at.getText() :    // get the text from alert box
		}
		else
		{
			System.err.println("Alert Box not clicked");
		}

	}

	public void displayConfirmBox()
	{
		WebElement ButtonClk = driver.findElement(By.xpath("//button[@onclick='confirmAlert()']"));
		ButtonClk.click();
		Alert at1 = driver.switchTo().alert();
		at1.dismiss();
		WebElement confirmele = driver.findElement(By.id("result"));
		String value = confirmele.getText();
		System.out.println(value);	
	}
	public void confirmPromptBox()
	{
		WebElement Btnclick = driver.findElement(By.xpath("//button[@onclick='confirmPrompt()']"));
		Btnclick.click();
		Alert at3 = driver.switchTo().alert();
		String value =  at3.getText();
		System.out.println(value);             // Need to check with bala for sendkeys operation
		at3.accept();
		WebElement ele = driver.findElement(By.id("result1"));
		String actualvalue = ele.getText();
		System.out.println(actualvalue);

	}

	public static void main(String[] args) throws InterruptedException {
		HandleAlerts obj = new HandleAlerts();
		obj.openBrowser();
		obj.acceptAlertBox();
		obj.displayConfirmBox();
		obj.confirmPromptBox();
	}

}
