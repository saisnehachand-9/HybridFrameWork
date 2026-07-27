package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import Utilities.DataProviders;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

/*
 * Data   is   Valid  ->login Success  ->testpass ->logout
 *                    ->login fail  ->testfail
 * 
 * Data   is  InValid  ->login Failure  ->testpass ->
 *                     ->login Success  ->testFail ->logout
 */

public class TC_LoginDataDrivenTest extends BaseClass {

	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups="DataDriven" ) // getting dataprovider from diff class
	public void verify_loginDDT(String email,String pwd,String expected_res) {
		
		
		logger.info("********* Starting TC_LoginDataDrivenTest *******************");
		try {
	HomePage hp=new HomePage(driver);
	hp.clickMyAccount();
	hp.clickLogin();
	
	// login page
	LoginPage login =new LoginPage(driver);
	login.setEmail(email);
	login.setPassword(pwd);
	login.clickLogin();
	
	// MyAccount
	MyAccountPage account=new MyAccountPage(driver);
	boolean targetPage=account.isAccountPageExists();
	/*
	 * Data   is   Valid  ->login Success  ->testpass ->logout
	 *                    ->login fail  ->testfail
	 * 
	 * Data   is  InValid  ->login Failure  ->testpass ->
	 *                     ->login Success  ->testFail ->logout
	 */
	
	if(expected_res.equalsIgnoreCase("Valid"))
	{
		if(targetPage==true)
			
		{
			account.clickLogout();
			Assert.assertTrue(true);
			
		}
		else
		{
			Assert.assertTrue(false);
		}
	}
	if(expected_res.equalsIgnoreCase("Invalid"))
	{
        if(targetPage==true)
			
		{
			account.clickLogout();
			Assert.assertTrue(false);
			
		}
		else
		{
			Assert.assertTrue(true);
		}
	}
	}
	catch(Exception e) {
		Assert.fail();
	}
	logger.info("********* Finished TC_LoginDataDrivenTest *******************");
	}
	
	
}
