package com.mystore.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class accountCreationDetails 
{
//1.createn object of webdriver  ldriver means local driver
	
	WebDriver ldriver;
	
	public accountCreationDetails (WebDriver rdriver)//constructor
	{
		ldriver=rdriver;//rdriver means remote driver
		
		PageFactory.initElements(rdriver, this);
	}
	
	//identify webelememnts
		@FindBy(id = "id_gender2 ")
		WebElement titleMrs;
		
		@FindBy(id = "customer_firstname")
		WebElement custfirstname;
		
		@FindBy(id = "customer_lastname")
		WebElement custlastname;
		
		
		@FindBy(id = "passwd")
		WebElement password;
		
		@FindBy(id = "uniform-id_state")
		WebElement State;//
		
		@FindBy(id="submitAccount")
		WebElement register;
		
		
		
		
		//perform action to identify elements
		
		public void selectTitleMrs()
		{
			titleMrs.click();
		}
		public void enterCustomerFirstName(String fname)
		{
			custfirstname.sendKeys(fname);
		}
		public void enterCustomerLastName(String lname )
		{
			custlastname.sendKeys(lname);
		}
		public void enterpassword(String pwd )
		{
			password.sendKeys(pwd);;
		}
		public void enterstate(String text )
		{
			Select obj=new Select(State);
			obj.selectByVisibleText(text);
		}
		public void clickonregisterbutton( )
		{
			register.click();
		}
		
		
		
}
