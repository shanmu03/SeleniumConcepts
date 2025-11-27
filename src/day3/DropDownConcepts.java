package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import common.SeleniumGenerics;

public class DropDownConcepts extends SeleniumGenerics{
	
	public WebDriver driver = null;
	
	
	public void selectDropDown()
	
	{
		WebElement newAccount = driver.findElement(By.linkText("Create new account"));
		newAccount.click();
		WebElement monthEle = driver.findElement(By.xpath("//Select[@title='Month']"));
		Select st = new Select(monthEle);
		String Actualvalue = st.getFirstSelectedOption().getText();
		System.out.println(Actualvalue);
		//st.selectByValue("3");
		//st.selectByIndex(5);
		st.selectByVisibleText("Apr");
	
		String selectedvalue = st.getFirstSelectedOption().getText();
		System.out.println(selectedvalue);
				
		}
public static void main(String[] args) {
	DropDownConcepts obj = new DropDownConcepts();
	obj.driver = obj.openBrowser("Chrome", "https://www.facebook.com/");
	obj.selectDropDown();
	
	//  //input[@id='sex']
	//  (//input[@id='sex'])[3]
	//   //input[@id ='sex' and @value='-1']	
}
}
