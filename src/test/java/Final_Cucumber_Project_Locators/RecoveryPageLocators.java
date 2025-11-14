package Final_Cucumber_Project_Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Final_Cucumber_Project_Utility.BaseClass;

public class RecoveryPageLocators extends BaseClass{

	public RecoveryPageLocators () {
		PageFactory.initElements(driver, this);
		}
	
	@FindBy(linkText = "Forgot password?")
	public WebElement forgotPasswordLink;
	
	@FindBy(id = "Email")
	public WebElement emailField;
	
	@FindBy(css = "button.password-recovery-button")
	public WebElement recoverButton;
	
	@FindBy(xpath = "//div[contains(@class,'bar-notification') and contains(@class, 'success')]/p")
	public WebElement successMessage;
	
	
}
