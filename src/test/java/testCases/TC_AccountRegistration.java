package testCases;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import pageObjects.AccountRegistration;
import pageObjects.HomePage;

public class TC_AccountRegistration  extends BaseClass{
	
	
	@Test(groups={"Regression","Master"})
	void verify_AccountRegistration()
	{
		
		logger.info(" Test Case Started its Execution ");
		try {
		HomePage hp=new HomePage(driver);
		
		hp.clickMyAccount();
		logger.info(" clicked on Register Link ");
		hp.clickRegister();
		logger.info(" Providing customer details ");
		
		AccountRegistration ar=new AccountRegistration(driver);
		ar.setFirstName(randomAlphabets());   // this randomAlphabets() coming from  BaseClass as this class inherited that class
		ar.setLastName(randomAlphabets());
		ar.setEmail(randomAlphabets()+"@gmail.com");
		ar.setPhoneNo(RandomStringUtils.secure().nextNumeric(10));
		String pwd=alphaNumbers();
		ar.setPassword(pwd);
		ar.setConfirmPassword(pwd);
		ar.clickSubscribe();
		ar.clickPolicy();
		ar.clickContinue();
		logger.info(" Validating Expected Message ");
		String confMsg=ar.getConfirmationMessage();
		Assert.assertEquals(confMsg,"Your Account Has Been Created!");
		}
		
		catch(Exception e)
		{
			
			Assert.fail(e.getMessage());
			
	     }
		logger.info("*** Test TC_AccountRegistration Execution got Finished ***");
	}
	
	
	@AfterClass(groups= {"Sanity","Regression"})
	public
	void tearDown()
	{
		driver.close();
	}
}
