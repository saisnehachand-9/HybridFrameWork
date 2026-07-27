package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC_Login  extends BaseClass{

	
	@Test(groups={"Sanity","Master"})
     public  void verify_Login()
     {
	
		logger.info("************ TestCase VerifyLogin started its Execution **********");
		try {
    	 HomePage hp=new HomePage(driver);
    	 hp.clickMyAccount();
    	
    	 hp.clickLogin();
    	 
    	 LoginPage lp=new LoginPage(driver);
    	
    	 lp.setEmail(p.getProperty("email"));
    	 lp.setPassword(p.getProperty("password"));
    	 lp.clickLogin();
    	 
    	 //MyAccount
    	 MyAccountPage mp=new MyAccountPage(driver);
    	boolean status= mp.isAccountPageExists();
    	Assert.assertEquals(status,true);
		}
    	catch(Exception e)
		{
    		Assert.fail();
		}
    	 logger.info("******** Finished TC_LoginTest **********");
       }
	
	
	
}
