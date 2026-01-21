package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		
		
	}

	@FindBy(xpath="//a[normalize-space()='Register']") 
	WebElement register;
	public void clickRegister()
	{
		register.click();
		
	}
	@FindBy(xpath="//input[@name='username']") 
	WebElement loginusername;
	
	@FindBy(xpath="//input[@name='password']") 
	WebElement loginpassword;
	
	@FindBy(xpath="//input[@value='Log In']") 
	WebElement btnlogin;

	public void setUsername(String uname)
	{
		loginusername.sendKeys(uname);
		}
	
	public void setPassword(String pwd)
	{
		loginpassword.sendKeys(pwd);;
	}
	public void clicklogin()
	{
		btnlogin.click();
	}
}
