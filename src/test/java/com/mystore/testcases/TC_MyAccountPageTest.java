package com.mystore.testcases;

import java.io.IOException;

import org.testng.annotations.Test;

import com.mystore.pageobject.accountCreationDetails;
import com.mystore.pageobject.indexPage;
import com.mystore.pageobject.myAccount;
import com.mystore.pageobject.registeredUserAccount;

import freemarker.log.Logger;
import junit.framework.Assert;

public class TC_MyAccountPageTest extends BaseClass 
{
	@Test(enabled=false)
   public void verifyRegistrationAndLogin() 
   {
	
		logger.info("verify login test execution started.....");
		   
	   
	   indexPage pg=new indexPage(driver);
	   pg.clickOnSignIn();
	   logger.info("clicked on signinlink");
	   
	   
	   myAccount myAcpg=new myAccount(driver);
	  myAcpg.enterCreateEmailAddress("cs123@gmail.com");
	  myAcpg.clickSubmitCreate();
	  logger.info("clicked on create an account button");
	  
	  
	  accountCreationDetails accCreationpg=new accountCreationDetails(driver);
	  accCreationpg.selectTitleMrs();
	  accCreationpg.enterCustomerFirstName("prachi");
	  accCreationpg.enterCustomerLastName("Gotte");
	  accCreationpg.enterpassword("Prashant@123");
	  accCreationpg.enterstate("Aalabama");
	  logger.info("entered user details on account creation page");

	  
	  
	 accCreationpg.clickonregisterbutton();
	  logger.info("clicked on register button");
	  
	  registeredUserAccount regUser=new registeredUserAccount(driver);
	  String userName=regUser.getUserName();
	  
	  Assert.assertEquals("Prashant Gotte", userName);}
	
	public void VerifyLogin() throws IOException
	{
		 indexPage pg=new indexPage(driver);
		   pg.clickOnSignIn();
		   logger.info("clicked on signinlink");
		   
		   
		   myAccount myAcpg=new myAccount(driver);
		   
		   myAcpg.enterEmailAddress("cs123@gmail.com");
		   logger.info("enter email address");
			  
		   myAcpg.enterPassword("cs923");
		   logger.info("enter password");
			  
		   myAcpg.clickSubmit();
		   logger.info("clck on sign link");
			  
		   
		   
		   registeredUserAccount regUser=new registeredUserAccount(driver);
			  String userName=regUser.getUserName();
			  if(userName.equals("Prashant Gotte"))
			  {
				  logger.info("verifyLogin-passed");
				  Assert.assertTrue(true);
				  
			  }
			  else
			  {
				  logger.info("verifyLogin-failed");
				  captureScreenShot(driver, "VerifyLogin");
				  Assert.assertTrue(false);
			  }
		   
	}
}

