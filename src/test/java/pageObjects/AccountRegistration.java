package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistration extends BasePAGE {

	public AccountRegistration(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
  
	 
       @FindBy(xpath="//input[@id='input-firstname']")
       WebElement txtFirstName;
       
       @FindBy(xpath="//input[@id='input-lastname']")
       WebElement txtLastName;
       
       @FindBy(xpath="//input[@id='input-email']")
       WebElement txtEmail;
       
       @FindBy(xpath="//input[@id='input-telephone']")
       WebElement txtTelephone;
       
       @FindBy(xpath="//input[@id='input-password']")
       WebElement txtPassword;
       
       @FindBy(xpath="//input[@id='input-confirm']")
       WebElement txtConfirmPassword;
       
       @FindBy(xpath="//input[@name='newsletter' and @value='0']")
       WebElement radioSubscribeYes;
         
       @FindBy(xpath="//input[@name='agree']")
       WebElement checkAgree;
       
       @FindBy(xpath="//input[@value='Continue'] ")
       WebElement btnContinue;

       @FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
       WebElement msgConfirmation;
       
       public void setFirstName(String fname)
       {
    	   txtFirstName.sendKeys(fname);
       }
       public void setLastName(String lname)
       {
    	   txtLastName.sendKeys(lname);
       }
       public void setEmail(String email)
       {
    	   txtEmail.sendKeys(email);
       }
       public void setPhoneNo(String mblNo)
       {
    	   txtTelephone.sendKeys(mblNo);
       }
       public void setPassword(String pwd)
       {
    	   txtPassword.sendKeys(pwd);
       }
       public void setConfirmPassword(String pwd)
       {
    	   txtConfirmPassword.sendKeys(pwd);
       }
       
       public void clickSubscribe()
       {
    	   radioSubscribeYes.click();
       }
       public void clickPolicy()
       {
    	   checkAgree.click();
       }
       public void clickContinue()
       {
    	   btnContinue.click();
       }

 
       public String getConfirmationMessage()
       {
    	   String storeResult=msgConfirmation.getText();
    	   try
    	   {
    		   return storeResult;
    	   }
    	   catch(Exception e)
    	   {
    		   return e.getMessage();
    	   }
       }


}
