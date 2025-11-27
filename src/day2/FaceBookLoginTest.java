package day2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FaceBookLoginTest {
     //String name = null;
	public WebDriver driver = null;

	public void openBrowser()
	{
		//System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		//WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.id("id")));
		//element.click();
	}

	public void CreateAccount()
	{

		WebElement newaccount= driver.findElement(By.linkText("Create new account"));
		newaccount.click();
		WebElement firstName = driver.findElement(By.name("firstname"));
		firstName.sendKeys("Shanmu");
		System.out.println(firstName.getAttribute("value"));
		System.out.println(firstName.getAttribute("placeholder"));
		WebElement lastName= driver.findElement(By.name("lastname"));
		lastName.sendKeys("priyan");
		System.out.println(lastName.getAttribute("value"));
		WebElement emailAddress = driver.findElement(By.name("reg_email__1"));
		emailAddress.sendKeys("shanmugamkuduff@04@gmail.com");
		WebElement newpassword = driver.findElement(By.name("reg_passwd__"));
		newpassword.sendKeys("hdnndy757@");
		WebElement signup =driver.findElement(By.name("websubmit"));
		String buttonText = signup.getText();
		System.out.println(buttonText);
		signup.click();
		driver.switchTo().newWindow(WindowType.TAB);
	}

	public static void main(String[] args) {
		FaceBookLoginTest obj = new FaceBookLoginTest();
		obj.openBrowser();
		obj.CreateAccount();
	}

}
