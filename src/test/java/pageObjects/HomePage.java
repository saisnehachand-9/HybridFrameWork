package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePAGE {

	public HomePage(WebDriver driver) {
		super(driver);  
		
	}
	
	// Locators
	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement lnkMyAccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement lnkRegister;
	
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement lnkLogin;
	
	//Action methods
	
	public void clickMyAccount()
	{
		 System.out.println("Clicking My Account");
		lnkMyAccount.click();
	}
	public void clickRegister()
	{
		System.out.println("Waiting for Register");

		WebDriverWait wait=
	            new WebDriverWait(driver,
	                    Duration.ofSeconds(10));

	    wait.until(
	            ExpectedConditions
	            .elementToBeClickable(lnkRegister));
	    System.out.println("Register became visible");

	    lnkRegister.click();
	}
	public void clickLogin()
	{
		lnkLogin.click();
	}

}
