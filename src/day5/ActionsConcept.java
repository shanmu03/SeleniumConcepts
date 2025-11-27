package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import common.SeleniumGenerics;

public class ActionsConcept extends SeleniumGenerics{

	public WebDriver driver =null;


	public void moveTOElement()
	{
		Actions act = new Actions(driver);
		WebElement courseEle = driver.findElement(By.xpath("//a[contains(text(),'Courses')]"));
		act.moveToElement(courseEle).perform();

		WebElement testingEle = driver.findElement(By.xpath("//a[contains(text(),' Software Testing')]"));
		act.moveToElement(testingEle).perform();
		//Thread.sleep(3000);
		WebElement seleniumEle = driver.findElement(By.xpath("//a[contains(text(),'Selenium')]"));
		act.moveToElement(seleniumEle).click().build().perform();
	}
	public void moveToElement1()
	{
		Actions act = new Actions(driver);
		driver.findElement(By.xpath("//a[contains(text(),'Courses')]"));
		WebElement courseEle = driver.findElement(By.xpath("//a[contains(text(),'Courses')]"));
		WebElement testingEle = driver.findElement(By.xpath("//a[contains(text(),' Software Testing')]"));
		WebElement seleniumEle = driver.findElement(By.xpath("//a[contains(text(),'Selenium')]"));
		act.moveToElement(courseEle).moveToElement(testingEle).moveToElement(seleniumEle).click().build().perform();				
	}
	public static void main(String[] args) {
		ActionsConcept obj = new ActionsConcept();
		obj.driver = obj.openBrowser("Chrome", "https://intellectsoftwaretechnologies.com/");
		obj.moveTOElement();
	}
}
