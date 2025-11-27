package day5;

import org.openqa.selenium.WebDriver;

import common.SeleniumGenerics;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

//import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class Screenshots extends SeleniumGenerics{

	public WebDriver driver =null;

	// Step 1 : Download common IO jar - https://mvnrepository.com/artifact/commons-io/commons-io/2.17.0
	// Step 2:  Files --> Click Jar to download
	// Step 3: Copy the jar file paste in LIB folder
	// Step 4: Add the Jar to Build path 


	public void takeScreenShot() throws IOException 
	{
		
		Dimension dim = new Dimension(200, 500);
		driver.manage().window().setSize(dim);
		
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		// now copy the  screenshot to desired location using copyFile //method
	 FileUtils.copyFile(src, new File("./Screenshot/fullpage.png"));
	}

	public void takeElementScreenshot() throws IOException
	{
		driver.navigate().to("https://www.google.com/");
		WebElement element = driver.findElement(By.xpath("(//input[@value='Google Search'])[2]"));
		File scrFile = element.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(scrFile, new File("./Screenshot/eleImage.png"));
	}
	
	public static void main(String[] args) {
		Screenshots obj = new Screenshots();
		obj.driver = obj.openBrowser("Chrome", "http://intellectsoftwaretechnologies.com/");
	
		try {
		obj.takeScreenShot();
		obj.takeElementScreenshot();
		}catch (Exception e) {
			// TODO: handle exception
		}
	}

}
