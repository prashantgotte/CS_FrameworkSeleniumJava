package com.mystore.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class indexPage 
{
//1.createn object of webdriver  ldriver means local driver
	
	WebDriver ldriver;
	
	public indexPage (WebDriver rdriver)//constructor
	{
		ldriver=rdriver;//rdriver means remote driver
		
		PageFactory.initElements(rdriver, this);
	}
	
	
	//identify webelememnts
	@FindBy(linkText = "Sign in")
	WebElement signIn;
	
	
	//Identify action on webelement
	
	public void clickOnSignIn()
	{
		signIn.click();
	}
	
}
