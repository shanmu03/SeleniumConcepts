package day4;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import common.SeleniumGenerics;

public class WebTableConcept extends SeleniumGenerics{

	public WebDriver driver = null;
	
	public void getDatFromTable() 
	{
		WebElement table = driver.findElement(By.xpath("//div[@class='table-responsive table-sortable']/table/tbody"));
		
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		System.out.println(rows.size());
		for(int i =0; i<rows.size(); i++)
		{
			List<WebElement> cells = rows.get(i).findElements(By.tagName("td"));
			for(int j = 0; j< cells.size();j++)
			{
				String value = cells.get(j).getText();
				System.out.print(value + " | ");
				if(value.contains("ADMIN"))
				{
					int count = i+1;
					WebElement ele = driver.findElement(By.xpath("(//input[@id='active'])["+count+"]"));
					ele.click();
				}
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		
		WebTableConcept obj = new WebTableConcept();
		obj.driver = obj.openBrowser("chrome", "https://playground.intellectsoftwareacademy.com/webtable");
		obj.getDatFromTable();
	}
}
