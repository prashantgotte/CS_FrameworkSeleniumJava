package com.mystore.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class myAccount {
//crrete object of weebdriver	
WebDriver ldriver;

//constructor
	
	public myAccount (WebDriver rdriver)
	{
		ldriver=rdriver;
		
		PageFactory.initElements(rdriver, this);
	}
	
	
	//identify webelememnts
	@FindBy(id = " email_create")
	WebElement createEmailId;
	
	
	@FindBy(id="SubmitCreate")
	WebElement SubmitCreate;
	
	@FindBy(id = " email")
	WebElement RegisteredUserEmail;
	
	
	@FindBy(id = " passwd")
	WebElement RegisteredUserpwd;
	
	@FindBy(id = " SubmitLogin")
	WebElement submitlogin;
	
	
	//Identify action on webelement
	
	public void enterCreateEmailAddress(String emailAdd)
	{
		createEmailId.sendKeys(emailAdd);
	}
	
	public void clickSubmitCreate()
	{
		SubmitCreate.click();
	}
	
	
	
	//Action Methods for Already registered users
	
		public void enterEmailAddress(String emailAdd)
		{
			RegisteredUserEmail.sendKeys(emailAdd);
		}
		
		public void enterPassword(String pwd)
		{
			RegisteredUserpwd.sendKeys(pwd);;
		}
		
		
		public void clickSubmit()
		{
			submitlogin.click();
		}

}
