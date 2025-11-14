package Final_Cucumber_Project_Locators;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import Final_Cucumber_Project_Utility.BaseClass;

public class LoginLocators extends BaseClass {

	public LoginLocators () {
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath = "//a[@class='ico-login']")
	public WebElement loginLink;
	
	@FindBy(id = "Email")
	public WebElement email;
	
	@FindBy(id = "Password")
	public WebElement password;
	
	@FindBy(className = "login-button")
	public WebElement loginButton;
	
	@FindBy(id = "Email-error")
	public WebElement wrongEmailError;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
