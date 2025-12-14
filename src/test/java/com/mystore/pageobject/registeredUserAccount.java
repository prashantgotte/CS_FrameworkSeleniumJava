package com.mystore.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class registeredUserAccount
{
	//1.createn object of webdriver  ldriver means local driver
	
		WebDriver ldriver;
		
		public registeredUserAccount (WebDriver rdriver)//constructor
		{
			ldriver=rdriver;//rdriver means remote driver
			
			PageFactory.initElements(rdriver, this);
		}
		
		
		//identify webelememnts
		@FindBy(xpath = "//a[@title='View my customer account']")
		WebElement userName;
		
		
		//Identify action on webelement
		
		public String getUserName()
		{
			String text=userName.getText();
			return text;
		}
}
