package day3;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Facebook {

	WebDriver driver = null;
	
	public void openBrowser()
	{
		System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	public void createNewAccount() {

		WebElement createnew = driver.findElement(By.partialLinkText("Create new account"));
		createnew.click();
		//driver.findElement(By.xpath("//img[@alt='Facebook']")).getAttribute("Value");
		WebElement firstname =driver.findElement(By.xpath("//input[@type='text'][1]"));
		firstname.sendKeys("kicha");
		WebElement lastname = driver.findElement(By.name("lastname"));
		lastname.sendKeys("manoj");
		WebElement email= driver.findElement(By.name("reg_email__"));
		email.sendKeys("sanrtnm@yahoo.com");
		WebElement password = driver.findElement(By.name("reg_passwd__"));
		password.sendKeys("nopassword");
	}
	public void dropdownday()
	{
          WebElement day = driver.findElement(By.id("day"));
          Select st = new Select(day);
          st.selectByIndex(20);
	}
	public void dropdownmonth()
	{
       WebElement monthEle = driver.findElement(By.id("month"));
       Select st1 = new Select(monthEle);
       st1.selectByVisibleText("Apr");
       }
	public void dropdownyear()
	{
		 WebElement yearEle = driver.findElement(By.id("year"));
	       Select st1 = new Select(yearEle);
	       st1.selectByValue("2022");
	}
	public void gender()
	{  
		WebElement toggleEle = driver.findElement(By.xpath("//input[@value='-1']"));
		toggleEle .click();
	}
		public void signUp()
		{
			WebElement signEle = driver.findElement(By.name("websubmit"));
			signEle.click();
		}
		public void getAllLinks()
		{
			List<WebElement> allLinkElements = driver.findElements(By.tagName("select"));
			System.out.println(allLinkElements.size());
			
			for (WebElement linkElement : allLinkElements) 
			{
				System.out.println(linkElement.getText());
			}
		}		
		
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Facebook fb = new Facebook();
		fb.openBrowser();
		fb.createNewAccount();
		fb.dropdownday();
		fb.dropdownmonth();
		fb.dropdownyear();
		fb.gender();
		fb.signUp();
		fb.getAllLinks();

	}

}
