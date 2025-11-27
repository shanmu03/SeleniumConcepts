package day5;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import common.SeleniumGenerics;

public class FindElements extends SeleniumGenerics{

	public WebDriver driver =null;
	
	public void getAllLinks()
	{
		List<WebElement> allLinkElements = driver.findElements(By.tagName("a"));
		
//		for (int i =0 ; i<allLinkElements.size();i++)
//		{
//			String Value = allLinkElements.get(i).getText();
//			System.out.println(Value);
//		}
		System.out.println(allLinkElements.size());
		
		for (WebElement linkElement : allLinkElements) 
		{
			System.out.println(linkElement.getText());
		}
	}		

	public static void main(String[] args) {
	FindElements obj = new FindElements();
	obj.driver = obj.openBrowser("chrome", "https://www.google.com/");
	obj.getAllLinks();
		
	}
}
